package cc.uncarbon.module.coupon.lock;

import java.time.Duration;
import java.util.Optional;

/**
 * 优惠券互斥锁 SPI
 * <p>仅用于后台任务互斥（回灌、投递、超时释放等），业务正确性不依赖分布式锁；
 * 调用方必须以 try-with-resources 使用，且锁要包在 {@code @Transactional} 方法的外层，确保事务提交后才释放</p>
 */
public interface CouponLockProvider {

    /**
     * 尝试获取互斥锁
     *
     * @param key  锁键，实现方不得改动调用方传入的键语义
     * @param wait 最多等待时长；必须为正数且不超过实现方上限
     * @param lease 持有时长上限；必须为正数且不超过实现方上限
     * @return 拿到锁时返回句柄；等待超时返回 {@link Optional#empty()}
     */
    Optional<CouponLockHandle> tryAcquire(String key, Duration wait, Duration lease);

}
