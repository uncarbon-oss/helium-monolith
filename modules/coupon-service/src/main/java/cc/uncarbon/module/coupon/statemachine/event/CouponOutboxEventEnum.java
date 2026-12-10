package cc.uncarbon.module.coupon.statemachine.event;

/**
 * 事件发件箱状态机事件；事件名即状态流水的 event_code
 */
public enum CouponOutboxEventEnum {

    DELIVER,
    GIVE_UP,
    RETRY,

}
