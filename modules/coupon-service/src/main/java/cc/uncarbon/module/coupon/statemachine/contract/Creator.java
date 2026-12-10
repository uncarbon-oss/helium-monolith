package cc.uncarbon.module.coupon.statemachine.contract;

/**
 * 起始边的状态写入
 * <p>由于新行尚不存在，由本动作把新行以目标状态落库；落库以外的副作用仍放在 {@link Action} 中</p>
 *
 * @param <C> 流转上下文类型
 * @param <S> 状态枚举
 */
@FunctionalInterface
public interface Creator<C, S> {

    /**
     * @param ctx 流转上下文
     * @param to  目标状态，新行的状态列必须置为该值
     * @return 新行主键
     */
    long create(C ctx, S to);

}
