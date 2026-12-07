package cc.uncarbon.module.coupon.lock;

import cc.uncarbon.framework.helium.redis.lock.RedisDistributedLock;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * 优惠券互斥锁装配
 * <p>通过 {@code coupon.lock.provider} 切换实现：redis（默认）| pg</p>
 */
@Configuration
@EnableConfigurationProperties(CouponLockProperties.class)
public class CouponLockConfiguration {

    @Bean
    public CouponLockProvider couponLockProvider(CouponLockProperties properties,
                                                 ObjectProvider<RedisDistributedLock> distributedLock,
                                                 ObjectProvider<JdbcTemplate> jdbcTemplate) {
        return switch (properties.getProvider()) {
            case "pg" -> new PgAdvisoryCouponLockProvider(
                    jdbcTemplate.getIfAvailable(() -> {
                        throw new IllegalStateException("coupon.lock.provider=pg 需要可用的 JdbcTemplate");
                    }), properties);
            case "redis" -> new RedisCouponLockProvider(
                    distributedLock.getIfAvailable(() -> {
                        throw new IllegalStateException("coupon.lock.provider=redis 需要可用的 RedisDistributedLock");
                    }), properties);
            default -> throw new IllegalStateException("未知的 coupon.lock.provider: " + properties.getProvider());
        };
    }

}
