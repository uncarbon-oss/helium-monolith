package cc.uncarbon.module.coupon.statemachine.definition;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.coupon.statemachine.contract.Action;
import cc.uncarbon.module.coupon.statemachine.contract.Creator;
import cc.uncarbon.module.coupon.statemachine.contract.Guard;
import cc.uncarbon.module.coupon.statemachine.contract.RowPatch;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.Getter;

import java.util.*;
import java.util.function.BiConsumer;

/**
 * 状态机定义：一张不可变的转移表
 * <p>转移表的合法性由 {@link #validate()} 给出，只在单元测试或启动自检中调用，不参与运行期流转</p>
 *
 * @param <S> 状态枚举
 * @param <E> 事件枚举
 * @param <C> 流转上下文类型
 */
@Getter
public final class StateMachineDef<S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C> {

    private final String machineCode;

    /**
     * 初始状态：行以该状态直接落库，不经过任何转移；由起始边创建行的状态机为 null
     */
    private final S initial;

    /**
     * 起始伪状态：代表行尚不存在，不是落库状态；没有起始边的状态机为 null
     */
    private final S start;

    private final Set<S> terminals;

    private final List<Transition<S, E, C>> transitions;


    private StateMachineDef(String machineCode, S initial, S start, Set<S> terminals, List<Transition<S, E, C>> transitions) {
        this.machineCode = machineCode;
        this.initial = initial;
        this.start = start;
        this.terminals = Collections.unmodifiableSet(new LinkedHashSet<>(terminals));
        this.transitions = List.copyOf(transitions);
    }

    public static <S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C> Builder<S, E, C> builder(String machineCode) {
        return new Builder<>(machineCode);
    }

    /**
     * 按 (当前状态, 事件) 查找转移
     *
     * @param from  当前状态；起始边以起始伪状态作为当前状态
     * @param event 触发事件
     */
    public Optional<Transition<S, E, C>> find(S from, E event) {
        Objects.requireNonNull(event, "event 不得为空");
        return transitions.stream()
                .filter(transition -> transition.from().contains(from) && transition.event() == event)
                .findFirst();
    }

    /**
     * @return 该转移是否从起始伪状态出发
     */
    public boolean isStartEdge(Transition<S, E, C> transition) {
        return start != null && transition.from().contains(start);
    }

    /**
     * 合法性检查：有入口、状态可达、终态无出边、同一 (from, event) 不重复
     *
     * @return 违例描述，为空表示合法
     */
    public List<String> validate() {
        List<String> violations = new ArrayList<>();
        List<Transition<S, E, C>> startEdges = transitions.stream().filter(this::isStartEdge).toList();

        if (initial == null && startEdges.isEmpty()) {
            violations.add("缺少入口：既没有初始状态，也没有起始边");
        }

        // 可达性从入口出发：初始状态，以及各起始边的目标状态
        Set<S> reachable = new HashSet<>();
        Deque<S> pending = new ArrayDeque<>();
        if (initial != null) {
            pending.add(initial);
        }
        startEdges.forEach(edge -> pending.add(edge.to()));
        while (!pending.isEmpty()) {
            S state = pending.poll();
            if (reachable.add(state)) {
                transitions.stream()
                        .filter(transition -> transition.from().contains(state))
                        .map(transition -> transition.to())
                        .forEach(pending::add);
            }
        }

        S anyStatus = initial != null ? initial : start;
        if (anyStatus == null && !transitions.isEmpty()) {
            anyStatus = transitions.get(0).to();
        }
        if (anyStatus != null) {
            for (S status : anyStatus.getDeclaringClass().getEnumConstants()) {
                if (status != start && !reachable.contains(status)) {
                    violations.add("不可达状态 " + status);
                }
            }
        }

        Set<String> seen = new HashSet<>();
        for (Transition<S, E, C> transition : transitions) {
            for (S from : transition.from()) {
                if (!seen.add(from + "/" + transition.event())) {
                    violations.add("重复转移 " + from + " --" + transition.event() + "-->");
                }
            }
        }

        for (S terminal : terminals) {
            if (transitions.stream().anyMatch(transition -> transition.from().contains(terminal))) {
                violations.add("终态存在出边 " + terminal);
            }
        }
        return violations;
    }

    /**
     * 导出 Mermaid stateDiagram-v2；起始伪状态与初始状态渲染为 [*]
     */
    public String toMermaid() {
        StringBuilder mermaid = new StringBuilder();
        mermaid.append("stateDiagram-v2\n");
        mermaid.append("    %% 标注 audited 的流转写入状态流水，其余只打应用日志\n");
        if (initial != null) {
            mermaid.append("    [*] --> ").append(initial.name()).append('\n');
        }
        for (Transition<S, E, C> transition : transitions) {
            List<String> sources = isStartEdge(transition)
                    ? List.of("[*]")
                    : transition.from().stream().map(Enum::name).toList();
            for (String source : sources) {
                mermaid.append("    ").append(source).append(" --> ").append(transition.to().name())
                        .append(": ").append(transition.event().name());
                if (transition.audited()) {
                    mermaid.append(" audited");
                }
                mermaid.append('\n');
            }
        }
        for (S terminal : terminals) {
            mermaid.append("    ").append(terminal.name()).append(" --> [*]\n");
        }
        return mermaid.toString();
    }


    /*
    ----------------------------------------------------------------
                        构建器
    ----------------------------------------------------------------
     */

    /**
     * 转移表构建器
     * <p>每条转移按 from → on → to 的顺序声明，其后可追加 guard / create / action / patch / audited</p>
     */
    public static final class Builder<S extends Enum<S> & BaseEnum<Integer>, E extends Enum<E>, C> {

        private final String machineCode;
        private final List<Transition<S, E, C>> transitions = new ArrayList<>();
        private final Set<S> terminals = new LinkedHashSet<>();
        private S initial;
        private S start;
        /**
         * 正在声明的转移；下一条 from 或 build 时落表
         */
        private Pending pending;


        private Builder(String machineCode) {
            this.machineCode = Objects.requireNonNull(machineCode, "machineCode 不得为空");
        }

        /**
         * 声明初始状态：行以该状态直接落库，不经过转移
         */
        public Builder<S, E, C> initial(S state) {
            initial = Objects.requireNonNull(state, "初始状态不得为空");
            return this;
        }

        /**
         * 声明起始伪状态对应的枚举常量；从它出发的转移即起始边，由 create 落库新行
         */
        public Builder<S, E, C> start(S state) {
            start = Objects.requireNonNull(state, "起始伪状态不得为空");
            return this;
        }

        @SafeVarargs
        public final Builder<S, E, C> terminal(S first, S... rest) {
            terminals.add(Objects.requireNonNull(first, "终态不得为空"));
            terminals.addAll(Arrays.asList(rest));
            return this;
        }

        @SafeVarargs
        public final Builder<S, E, C> from(S first, S... rest) {
            flush();
            Pending transition = new Pending();
            transition.from.add(Objects.requireNonNull(first, "转移起点不得为空"));
            transition.from.addAll(Arrays.asList(rest));
            if (isStartEdge(transition.from) && transition.from.size() > 1) {
                throw new IllegalStateException("状态机 " + machineCode + " 的起始伪状态 " + start + " 不能与其他状态并列作为转移起点");
            }
            pending = transition;
            return this;
        }

        public Builder<S, E, C> on(E event) {
            requireFrom().event = Objects.requireNonNull(event, "触发事件不得为空");
            return this;
        }

        public Builder<S, E, C> to(S to) {
            Pending transition = requireFrom();
            if (transition.event == null) {
                throw new IllegalStateException("状态机 " + machineCode + " 需先调用 on 声明触发事件");
            }
            transition.to = Objects.requireNonNull(to, "目标状态不得为空");
            return this;
        }

        public Builder<S, E, C> guard(Guard<C> guard) {
            requireTo().guard = Objects.requireNonNull(guard, "guard 不得为空");
            return this;
        }

        /**
         * 声明起始边的落库动作；只能用于起始边
         */
        public Builder<S, E, C> create(Creator<C, S> creator) {
            Pending transition = requireTo();
            if (!isStartEdge(transition.from)) {
                throw new IllegalStateException("状态机 " + machineCode + " 的转移 " + transition.event + " 不是起始边，不能声明 create");
            }
            transition.creator = Objects.requireNonNull(creator, "creator 不得为空");
            return this;
        }

        public Builder<S, E, C> action(Action<C> action) {
            requireTo().action = Objects.requireNonNull(action, "action 不得为空");
            return this;
        }

        /**
         * 声明随状态 CAS 一并生效的附加写入；入参第一个形参需显式写出实体的 {@code LambdaUpdateWrapper} 类型
         *
         * @param patch (实体更新条件, 流转上下文)
         */
        @SuppressWarnings("unchecked")
        public <T> Builder<S, E, C> patch(BiConsumer<LambdaUpdateWrapper<T>, ? super C> patch) {
            Pending transition = requireTo();
            if (isStartEdge(transition.from)) {
                throw new IllegalStateException("状态机 " + machineCode + " 的起始边 " + transition.event + " 以插入方式落库，不支持 patch");
            }
            transition.patch = (wrapper, ctx) -> patch.accept((LambdaUpdateWrapper<T>) wrapper, ctx);
            return this;
        }

        /**
         * 标记当前转移写入状态流水
         */
        public Builder<S, E, C> audited() {
            requireTo().audited = true;
            return this;
        }

        public StateMachineDef<S, E, C> build() {
            flush();
            return new StateMachineDef<>(machineCode, initial, start, terminals, transitions);
        }

        private void flush() {
            if (pending == null) {
                return;
            }
            requireTo();
            transitions.add(new Transition<>(pending.from, pending.event, pending.to,
                    pending.guard, pending.creator, pending.action, pending.patch, pending.audited));
            pending = null;
        }

        private Pending requireFrom() {
            if (pending == null) {
                throw new IllegalStateException("状态机 " + machineCode + " 需先调用 from 声明转移起点");
            }
            return pending;
        }

        private Pending requireTo() {
            Pending transition = requireFrom();
            if (transition.to == null) {
                throw new IllegalStateException("状态机 " + machineCode + " 需先依次调用 on、to 补全当前转移");
            }
            return transition;
        }

        private boolean isStartEdge(Set<S> from) {
            return start != null && from.contains(start);
        }

        /**
         * 正在声明的一次转移，可以理解为 {@link Transition} 的前身
         */
        private final class Pending {

            private final Set<S> from = new LinkedHashSet<>();
            private E event;
            private S to;
            private Guard<C> guard;
            private Creator<C, S> creator;
            private Action<C> action;
            private RowPatch<C> patch;
            private boolean audited;

        }

    }

}
