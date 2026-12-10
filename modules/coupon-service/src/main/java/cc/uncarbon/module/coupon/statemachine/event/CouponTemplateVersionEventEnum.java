package cc.uncarbon.module.coupon.statemachine.event;

/**
 * 母版版本状态机事件；事件名即状态流水的 event_code
 */
public enum CouponTemplateVersionEventEnum {

    SUBMIT,
    APPROVE,
    REJECT,
    DISCARD,
    RETIRE,

}
