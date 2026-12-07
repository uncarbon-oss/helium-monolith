package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 兑换码类型
 */
@EnumDict(name = "兑换码类型")
@Getter
@AllArgsConstructor
public enum RedeemCodeKindEnum implements BaseEnum<Integer> {

    UNIQUE(1, "一码一用"),
    SHARED(2, "通用口令"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
