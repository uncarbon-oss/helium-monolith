package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 投放计划状态：是否可领取还需结合时间与库存判断
 */
@EnumDict(name = "投放计划状态")
@Getter
@AllArgsConstructor
public enum IssuePlanStatusEnum implements BaseEnum<Integer> {

    DRAFT(1, "草稿"),
    PENDING_REVIEW(2, "待审核"),
    ACTIVE(3, "已生效"),
    PAUSED(4, "已暂停"),
    TERMINATED(5, "已终止"),
    SWITCH_PENDING(6, "切换版本待审"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
