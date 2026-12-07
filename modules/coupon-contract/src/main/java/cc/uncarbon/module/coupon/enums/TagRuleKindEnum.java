package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 母版版本适用范围规则类型
 */
@EnumDict(name = "范围规则类型")
@Getter
@AllArgsConstructor
public enum TagRuleKindEnum implements BaseEnum<Integer> {

    ITEM_INCLUDE(1, "商品包含"),
    ITEM_EXCLUDE(2, "商品排除"),
    ACTIVITY_EXCLUSIVE(3, "互斥活动"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
