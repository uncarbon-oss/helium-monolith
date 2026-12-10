package cc.uncarbon.module.coupon.statemachine.event;

/**
 * 核销单状态机事件；LOCK 同时用于首次锁定与超时释放后的重新锁定
 */
public enum CouponUsageEventEnum {

    LOCK,
    RELEASE,
    LOCK_TIMEOUT,
    CONFIRM,
    REFUND_PART,
    REFUND_ALL,

}
