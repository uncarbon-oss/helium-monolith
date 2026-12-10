package cc.uncarbon.module.coupon.statemachine.contract;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 状态流转上下文：前置条件与副作用的入参，执行器从中取状态流水所需的关联单号与备注
 * <p>需要更多入参的状态机，由其定义子类承载</p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class StateTransitionContext {

    /**
     * 关联单号：order_no、refund_no 或 request_no
     */
    private String bizNo;

    /**
     * 备注：如审核意见、暂停原因
     */
    private String remark;

}
