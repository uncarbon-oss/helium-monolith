package cc.uncarbon.module.coupon.statemachine.contract;

/**
 * 状态写入成功后的副作用
 * <p>与状态写入处于同一事务，抛出异常时随状态写入一并回滚</p>
 *
 * @param <C> 流转上下文类型
 */
@FunctionalInterface
public interface Action<C> {

    /**
     * @param ctx 流转上下文
     */
    void execute(C ctx);

    /**
     * 空动作：不执行任何副作用
     */
    static <C> Action<C> noop() {
        return ctx -> {
        };
    }

}
