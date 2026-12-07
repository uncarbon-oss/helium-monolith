package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 有效期模式
 */
@EnumDict(name = "有效期模式")
@Getter
@AllArgsConstructor
public enum ValidityModeEnum implements BaseEnum<Integer> {

    ABSOLUTE(1, "固定日期"),
    RELATIVE(2, "领取后N"),
    MIXED(3, "两者取早"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
