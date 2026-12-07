package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 母版状态：能否开新的投放计划
 */
@EnumDict(name = "母版状态")
@Getter
@AllArgsConstructor
public enum TemplateStatusEnum implements BaseEnum<Integer> {

    LISTED(1, "可投放"),
    UNLISTED(2, "暂停新投放"),
    ARCHIVED(3, "已归档"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
