package cc.uncarbon.module.coupon.lock;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.Duration;
import java.util.Optional;

/**
 * 基于 PG advisory lock 的互斥锁实现（降级方案）
 * <p>使用事务级 advisory lock，锁随事务提交 / 回滚自动释放，close 不做额外动作；
 * 因此调用方必须在事务内使用本实现，且锁要包在 {@code @Transactional} 方法的外层这一约定天然成立</p>
 */
@RequiredArgsConstructor
public class PgAdvisoryCouponLockProvider implements CouponLockProvider {

    private static final String TRY_LOCK_SQL = "SELECT pg_try_advisory_xact_lock(hashtextextended(?, 0))";

    private final JdbcTemplate jdbcTemplate;
    private final CouponLockProperties properties;

    @Override
    public Optional<CouponLockHandle> tryAcquire(String key, Duration wait, Duration lease) {
        validate(key, wait, lease);
        // 事务级 advisory lock 立即返回，不等待；wait 仅用于与 SPI 语义对齐
        Boolean acquired = jdbcTemplate.queryForObject(TRY_LOCK_SQL, Boolean.class, key);
        if (!Boolean.TRUE.equals(acquired)) {
            return Optional.empty();
        }
        return Optional.of(new Handle());
    }

    /**
     * 事务级 advisory lock 句柄；锁随事务结束自动释放
     */
    private static class Handle implements CouponLockHandle {

        @Override
        public boolean isHeld() {
            // 事务内始终持有，直到事务提交或回滚
            return true;
        }

        @Override
        public void close() {
            // 无需动作：事务级 advisory lock 随事务提交 / 回滚自动释放
        }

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
        if (wait.toMillis() > properties.getMaxWaitSeconds() * 1000) {
            throw new IllegalArgumentException("wait 超过上限 " + properties.getMaxWaitSeconds() + " 秒");
        }
        if (lease.toMillis() > properties.getMaxLeaseSeconds() * 1000) {
            throw new IllegalArgumentException("lease 超过上限 " + properties.getMaxLeaseSeconds() + " 秒");
        }
    }

}
