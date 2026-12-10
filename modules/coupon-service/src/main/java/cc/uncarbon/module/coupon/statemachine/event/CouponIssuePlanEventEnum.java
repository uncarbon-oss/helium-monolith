package cc.uncarbon.module.coupon.statemachine.event;

/**
 * 投放计划状态机事件；SUBMIT / APPROVE / REJECT 同时用于提交切换版本、审批与驳回切换
 */
public enum CouponIssuePlanEventEnum {

    SUBMIT,
    APPROVE,
    REJECT,
    PAUSE,
    RESUME,
    TERMINATE,

}
