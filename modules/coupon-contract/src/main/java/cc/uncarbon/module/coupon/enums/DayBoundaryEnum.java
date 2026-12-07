package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 领取后N的到期切分语义，均按北京时间
 */
@EnumDict(name = "领取后N日语义")
@Getter
@AllArgsConstructor
public enum DayBoundaryEnum implements BaseEnum<Integer> {

    ROLLING(1, "滚动"),
    NATURAL_DAY(2, "自然日"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
