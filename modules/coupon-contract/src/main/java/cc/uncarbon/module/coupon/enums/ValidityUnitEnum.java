package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 领取后N的单位；自然日语义只能搭配天
 */
@EnumDict(name = "有效期单位")
@Getter
@AllArgsConstructor
public enum ValidityUnitEnum implements BaseEnum<String> {

    MINUTE("minute", "分钟"),
    HOUR("hour", "小时"),
    DAY("day", "天"),


    ;@EnumValue
    private final String value;
    private final String label;

}
