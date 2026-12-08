package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 领取预校验脚本返回码解释；value 与脚本返回码一致（0 起始、9 未就绪），非落库枚举故无 @EnumValue
 */
@EnumDict(name = "领取预校验结果")
@Getter
@AllArgsConstructor
public enum ClaimPrecheckResultEnum implements BaseEnum<Integer> {

    PASS(200, "通过"),
    NOT_READY(1, "未就绪"),
    SOLD_OUT(2, "已领完"),
    PLAN_NOT_CLAIMABLE(3, "计划不可领"),
    EXCEED_TOTAL_LIMIT(4, "超过每人总限领"),
    EXCEED_PERIOD_LIMIT(5, "超过周期限领"),
    COOLDOWN(6, "冷却中"),

    ;private final Integer value;
    private final String label;

}
