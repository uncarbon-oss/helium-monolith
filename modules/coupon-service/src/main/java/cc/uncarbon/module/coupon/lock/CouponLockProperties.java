package cc.uncarbon.module.coupon.lock;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 优惠券互斥锁配置
 */
@Data
@NoArgsConstructor
@ConfigurationProperties(prefix = "coupon.lock")
public class CouponLockProperties {

    /**
     * 锁实现：redis（默认）| pg（PG advisory 降级实现，必须在事务内使用）
     */
    private String provider = "redis";

    /**
     * 单次获取锁的最大等待秒数上限，调用方传入的 wait 不得超过该值
     */
    private long maxWaitSeconds = 60;

    /**
     * 单次持锁的最大秒数上限，调用方传入的 lease 不得超过该值
     */
    private long maxLeaseSeconds = 3600;

}
