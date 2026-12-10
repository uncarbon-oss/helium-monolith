package cc.uncarbon.module.coupon.statemachine.event;

/**
 * 券实例状态机事件；事件名即状态流水的 event_code
 */
public enum CouponInstanceEventEnum {

    LOCK,
    RELEASE,
    LOCK_TIMEOUT,
    CONFIRM,
    REFUND_RETURN,
    INVALIDATE,

}
