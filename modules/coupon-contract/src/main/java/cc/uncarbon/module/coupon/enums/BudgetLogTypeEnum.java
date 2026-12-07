package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 预算流水动作类型
 */
@EnumDict(name = "预算流水类型")
@Getter
@AllArgsConstructor
public enum BudgetLogTypeEnum implements BaseEnum<Integer> {

    RESERVE(1, "发券占用"),
    CONSUME(2, "核销实耗"),
    RELEASE(3, "释放"),
    REFUND_BACK(4, "退款回冲"),
    TOP_UP(5, "追加预算"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
