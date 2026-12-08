package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 券实例状态：已过期由 effective_at/expire_at 计算得出，不落库
 */
@EnumDict(name = "券状态")
@Getter
@AllArgsConstructor
public enum CouponInstanceStatusEnum implements BaseEnum<Integer> {

    UNUSED(0, "未使用"),
    USED(1, "已使用"),
    LOCKED(2, "锁定中"),
    INVALIDATED(3, "已作废"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
