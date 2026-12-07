package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 部分退款时对券的处理策略
 */
@EnumDict(name = "部分退款策略")
@Getter
@AllArgsConstructor
public enum PartialRefundPolicyEnum implements BaseEnum<Integer> {

    NO_COMPENSATION(1, "不补偿"),
    ISSUE_COMPENSATION(2, "发补偿券"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
