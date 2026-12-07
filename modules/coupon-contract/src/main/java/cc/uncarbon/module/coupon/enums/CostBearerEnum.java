package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 券成本出资方类型
 */
@EnumDict(name = "出资方类型")
@Getter
@AllArgsConstructor
public enum CostBearerEnum implements BaseEnum<Integer> {

    PLATFORM(1, "平台"),
    MERCHANT(2, "商家"),
    SHARED(3, "共担"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
