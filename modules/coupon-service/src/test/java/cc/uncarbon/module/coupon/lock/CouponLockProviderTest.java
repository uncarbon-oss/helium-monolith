package cc.uncarbon.module.coupon.lock;

import cc.uncarbon.framework.helium.redis.lock.RedisDistributedLock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * {@link CouponLockProvider} 校验逻辑与 PG advisory 行为测试；
 * Redis 锁的真实互斥行为依赖 Redisson，由集成测试覆盖
 */
class CouponLockProviderTest {

    private CouponLockProperties properties;
    private RedisDistributedLock distributedLock;
    private RedisCouponLockProvider redisProvider;
    private JdbcTemplate jdbcTemplate;
    private PgAdvisoryCouponLockProvider pgProvider;

    @BeforeEach
    void setUp() {
        properties = new CouponLockProperties();
        distributedLock = Mockito.mock(RedisDistributedLock.class);
        redisProvider = new RedisCouponLockProvider(distributedLock, properties);
        jdbcTemplate = Mockito.mock(JdbcTemplate.class);
        pgProvider = new PgAdvisoryCouponLockProvider(jdbcTemplate, properties);
    }

    /**
     * key 空白、wait/lease 空或非正数、超过上限，均应抛出 IllegalArgumentException
     */
    @Test
    void rejectInvalidArguments() {
        Duration wait = Duration.ofSeconds(1);
        Duration lease = Duration.ofSeconds(10);

        for (CouponLockProvider provider : new CouponLockProvider[]{redisProvider, pgProvider}) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire(null, wait, lease));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire(" ", wait, lease));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", null, lease));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", Duration.ZERO, lease));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", Duration.ofSeconds(-1), lease));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", wait, null));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", wait, Duration.ZERO));
            Assertions.assertThrows(IllegalArgumentException.class, () -> provider.tryAcquire("k", wait, Duration.ofSeconds(-1)));
            Assertions.assertThrows(IllegalArgumentException.class,
                    () -> provider.tryAcquire("k", Duration.ofSeconds(properties.getMaxWaitSeconds() + 1), lease));
            Assertions.assertThrows(IllegalArgumentException.class,
                    () -> provider.tryAcquire("k", wait, Duration.ofSeconds(properties.getMaxLeaseSeconds() + 1)));
        }
    }

    /**
     * 拿到锁时应返回句柄且 close 释放；未拿到锁时应返回 empty 且不触发解锁
     */
    @Test
    void redisProviderAcquireAndRelease() {
        Duration wait = Duration.ofSeconds(1);
        Duration lease = Duration.ofSeconds(10);

        Mockito.when(distributedLock.tryLock("k", TimeUnit.MILLISECONDS, 1000, 10000)).thenReturn(true);
        Optional<CouponLockHandle> acquired = redisProvider.tryAcquire("k", wait, lease);
        Assertions.assertTrue(acquired.isPresent());
        Assertions.assertTrue(acquired.get().isHeld());
        acquired.get().close();
        Assertions.assertFalse(acquired.get().isHeld());
        Mockito.verify(distributedLock).unlockSafely("k");

        Mockito.when(distributedLock.tryLock("busy", TimeUnit.MILLISECONDS, 1000, 10000)).thenReturn(false);
        Assertions.assertTrue(redisProvider.tryAcquire("busy", wait, lease).isEmpty());
        Mockito.verify(distributedLock, Mockito.never()).unlockSafely("busy");
    }

    /**
     * PG advisory：查询返回 true 时拿到锁，返回 false 时 empty
     */
    @Test
    void pgProviderAcquire() {
        Duration wait = Duration.ofSeconds(1);
        Duration lease = Duration.ofSeconds(10);

        Mockito.when(jdbcTemplate.queryForObject(PgAdvisoryCouponLockProvider.TRY_LOCK_SQL, Boolean.class, "k"))
                .thenReturn(true);
        Assertions.assertTrue(pgProvider.tryAcquire("k", wait, lease).isPresent());

        Mockito.when(jdbcTemplate.queryForObject(PgAdvisoryCouponLockProvider.TRY_LOCK_SQL, Boolean.class, "busy"))
                .thenReturn(false);
        Assertions.assertTrue(pgProvider.tryAcquire("busy", wait, lease).isEmpty());
    }

}
