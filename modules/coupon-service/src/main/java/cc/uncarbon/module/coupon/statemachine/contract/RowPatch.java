package cc.uncarbon.module.coupon.statemachine.contract;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;

/**
 * 随状态 CAS 同一条 UPDATE 生效的附加写入
 * <p>用于追加 SET 列（如锁定时刻）或收紧 WHERE 条件（如限定用户）；
 * 追加的 WHERE 条件未命中时同样按影响行数不为 1 处理。不得再次 set 状态列，否则会产生重复列</p>
 *
 * @param <C> 流转上下文类型
 */
@FunctionalInterface
public interface RowPatch<C> {

    /**
     * @param wrapper 已带有主键、原状态条件与状态 SET 的更新条件，实际类型为具体实体的 {@code LambdaUpdateWrapper<实体>}
     * @param ctx     流转上下文
     */
    void apply(LambdaUpdateWrapper<?> wrapper, C ctx);

    /**
     * 空补丁：不追加任何 SET 列或 WHERE 条件
     */
    static <C> RowPatch<C> noop() {
        return (wrapper, ctx) -> {
        };
    }

}
