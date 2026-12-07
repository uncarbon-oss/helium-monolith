package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 出券方类型
 */
@EnumDict(name = "出券方类型")
@Getter
@AllArgsConstructor
public enum OwnerTypeEnum implements BaseEnum<Integer> {

    PLATFORM(1, "平台"),
    SHOP(2, "店铺"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
