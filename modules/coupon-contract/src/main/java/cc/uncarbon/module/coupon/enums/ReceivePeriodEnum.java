package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 每人每周期限领的周期，按北京时间自然周期切分，周一为一周第一天
 */
@EnumDict(name = "周期限领周期")
@Getter
@AllArgsConstructor
public enum ReceivePeriodEnum implements BaseEnum<String> {

    NONE("none", "不限"),
    DAY("day", "日"),
    WEEK("week", "周"),
    MONTH("month", "月"),


    ;@EnumValue
    private final String value;
    private final String label;

}
