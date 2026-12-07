package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 兑换码状态
 */
@EnumDict(name = "兑换码状态")
@Getter
@AllArgsConstructor
public enum RedeemCodeStatusEnum implements BaseEnum<Integer> {

    UNUSED(1, "未兑换"),
    REDEEMED(2, "已兑换"),
    DISABLED(3, "已停用"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
