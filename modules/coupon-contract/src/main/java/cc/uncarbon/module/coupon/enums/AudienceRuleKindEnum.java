package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 投放计划可领人群规则类型
 */
@EnumDict(name = "可领人群规则类型")
@Getter
@AllArgsConstructor
public enum AudienceRuleKindEnum implements BaseEnum<Integer> {

    INCLUDE(1, "包含"),
    EXCLUDE(2, "排除"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
