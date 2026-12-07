package cc.uncarbon.module.coupon.lock;

import cc.uncarbon.framework.helium.redis.lock.RedisDistributedLock;
import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * 基于 Redis 的互斥锁实现（默认）
 * <p>包装脚手架 {@link RedisDistributedLock}；close 时调用 unlockSafely，锁丢失或非本线程持有时静默降级</p>
 */
@RequiredArgsConstructor
public class RedisCouponLockProvider implements CouponLockProvider {

    private final RedisDistributedLock distributedLock;
    private final CouponLockProperties properties;

    @Override
    public Optional<CouponLockHandle> tryAcquire(String key, Duration wait, Duration lease) {
        validate(key, wait, lease);
        long waitMillis = wait.toMillis();
        long leaseMillis = lease.toMillis();
        boolean acquired = distributedLock.tryLock(key, TimeUnit.MILLISECONDS, (int) waitMillis, (int) leaseMillis);
        if (!acquired) {
            return Optional.empty();
        }
        return Optional.of(new Handle(key));
    }

    private void validate(String key, Duration wait, Duration lease) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("锁键不得为空");
        }
        if (wait == null || wait.isNegative() || wait.isZero()) {
            throw new IllegalArgumentException("wait 必须为正数");
        }
        if (lease == null || lease.isNegative() || lease.isZero()) {
            throw new IllegalArgumentException("lease 必须为正数");
        }
        if (wait.toMillis() > TimeUnit.SECONDS.toMillis(properties.getMaxWaitSeconds())) {
            throw new IllegalArgumentException("wait 超过上限 " + properties.getMaxWaitSeconds() + " 秒");
        }
        if (lease.toMillis() > TimeUnit.SECONDS.toMillis(properties.getMaxLeaseSeconds())) {
            throw new IllegalArgumentException("lease 超过上限 " + properties.getMaxLeaseSeconds() + " 秒");
        }
    }

    /**
     * Redis 锁句柄
     */
    @RequiredArgsConstructor
    private class Handle implements CouponLockHandle {

        private final String key;

        /**
         * 持有标记；unlockSafely 在锁丢失/易主时静默降级，此处只反映获取时刻的持有状态
         */
        private volatile boolean held = true;

        @Override
        public boolean isHeld() {
            return held;
        }

        @Override
        public void close() {
            if (held) {
                held = false;
                distributedLock.unlockSafely(key);
            }
        }

    }

}
