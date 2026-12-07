package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 优惠类型：满减（含无门槛）/ 折扣
 */
@EnumDict(name = "优惠类型")
@Getter
@AllArgsConstructor
public enum CouponTypeEnum implements BaseEnum<Integer> {

    AMOUNT_OFF(1, "满减"),
    DISCOUNT(2, "折扣"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
