package cc.uncarbon.module.coupon.lock;

/**
 * 优惠券互斥锁句柄
 * <p>通过 try-with-resources 使用；close 后锁立即释放</p>
 */
public interface CouponLockHandle extends AutoCloseable {

    /**
     * @return 当前线程是否仍持有该锁
     */
    boolean isHeld();

    @Override
    void close();

}
