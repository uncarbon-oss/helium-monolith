package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 预算流水的来源记录类型
 */
@EnumDict(name = "预算流水来源类型")
@Getter
@AllArgsConstructor
public enum BudgetSourceTypeEnum implements BaseEnum<Integer> {

    COUPON_INSTANCE(1, "券实例"),
    USAGE_ITEM(2, "核销明细"),
    REFUND_LOG(3, "退款流水"),
    MANUAL(4, "人工操作"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
