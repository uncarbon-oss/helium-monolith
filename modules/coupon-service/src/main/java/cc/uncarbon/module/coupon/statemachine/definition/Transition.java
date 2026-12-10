package cc.uncarbon.module.coupon.statemachine.definition;

import cc.uncarbon.module.coupon.statemachine.contract.Action;
import cc.uncarbon.module.coupon.statemachine.contract.Creator;
import cc.uncarbon.module.coupon.statemachine.contract.Guard;
import cc.uncarbon.module.coupon.statemachine.contract.RowPatch;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/**
 * 单次状态转移：from 中任一状态收到 event 后转为 to
 * <p>from 只含起始伪状态时为起始边：行尚不存在，由 creator 落库，不走 CAS</p>
 *
 * @param from    允许发起转移的状态集合
 * @param event   触发事件
 * @param to      目标状态
 * @param guard   前置条件，可为 null
 * @param creator 起始边的落库动作；非起始边为 null
 * @param action  状态写入成功后的副作用，可为 null
 * @param patch   随状态 CAS 一并生效的附加写入，可为 null
 * @param audited 是否写入状态流水；false 时只打应用日志
 */
public record Transition<S, E, C>(Set<S> from, E event, S to,
                                  Guard<C> guard, Creator<C, S> creator, Action<C> action, RowPatch<C> patch,
                                  boolean audited) {

    public Transition {
        // 1. LinkedHashSet: 防御性拷贝；2. unmodifiableSet: 避免再次修改 from
        from = Collections.unmodifiableSet(new LinkedHashSet<>(from));
        Objects.requireNonNull(event, "event 不得为空");
        Objects.requireNonNull(to, "to 不得为空");
        // 缺省的前置条件与副作用，置为空实现，执行器无需逐项判空
        guard = guard == null ? Guard.alwaysTrue() : guard;
        action = action == null ? Action.noop() : action;
        patch = patch == null ? RowPatch.noop() : patch;
    }

}
