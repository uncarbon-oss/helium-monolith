package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 一次退款对一张券的实际处理方式
 */
@EnumDict(name = "退款处理方式")
@Getter
@AllArgsConstructor
public enum RefundHandlingEnum implements BaseEnum<Integer> {

    NONE(1, "不处理"),
    RETURN_ORIGINAL(2, "原券退回"),
    ISSUE_COMPENSATION(3, "发补偿券"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
