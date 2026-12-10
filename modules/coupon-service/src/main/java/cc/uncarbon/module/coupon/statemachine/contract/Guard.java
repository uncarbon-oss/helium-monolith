package cc.uncarbon.module.coupon.statemachine.contract;

/**
 * 状态流转的前置条件
 * <p>返回 false 时执行器按非法流转处理；需要给出更精确提示的场景，直接在实现中抛出对应的业务异常</p>
 *
 * @param <C> 流转上下文类型
 */
@FunctionalInterface
public interface Guard<C> {

    /**
     * @param ctx 流转上下文
     * @return true 放行
     */
    boolean evaluate(C ctx);

    /**
     * 与另一前置条件取与；前者不通过时后者不执行
     */
    default Guard<C> and(Guard<C> other) {
        return ctx -> evaluate(ctx) && other.evaluate(ctx);
    }

    /**
     * 恒放行的前置条件
     */
    static <C> Guard<C> alwaysTrue() {
        return ctx -> true;
    }

}
