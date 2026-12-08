package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 核销单状态：一个订单一行
 */
@EnumDict(name = "核销单状态")
@Getter
@AllArgsConstructor
public enum UsageStatusEnum implements BaseEnum<Integer> {

    LOCKED(1, "已锁定"),
    CONFIRMED(2, "已确认"),
    RELEASED(3, "已释放"),
    REFUNDED_PARTIALLY(4, "部分退款"),
    REFUNDED_ALL(5, "全部退款"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
