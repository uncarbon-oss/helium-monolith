package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 券作废原因
 */
@EnumDict(name = "券作废原因")
@Getter
@AllArgsConstructor
public enum InvalidReasonEnum implements BaseEnum<Integer> {

    REVOKED_BY_OPERATOR(1, "运营收回"),
    RISK_FROZEN(2, "风控冻结"),
    PLAN_TERMINATED(3, "计划终止"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
