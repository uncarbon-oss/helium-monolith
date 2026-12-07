package cc.uncarbon.module.coupon.constant;

import java.time.ZoneId;

/**
 * 优惠券业务时区常量
 * <p>自然日切分、周期限领、可用时段等一切业务时间计算，必须使用本常量；禁止使用 JVM 系统默认时区</p>
 */
public final class CouponZone {

    /**
     * 业务计算统一时区：北京时间
     */
    public static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");

    private CouponZone() {
    }

}
