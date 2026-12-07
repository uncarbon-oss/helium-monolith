package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 券的发放渠道
 */
@EnumDict(name = "发放渠道")
@Getter
@AllArgsConstructor
public enum IssueChannelEnum implements BaseEnum<Integer> {

    USER_CLAIM(1, "用户领取"),
    SYSTEM_GRANT(2, "系统发放"),
    BATCH_IMPORT(3, "批量导入"),
    REDEEM_CODE(4, "兑换码"),
    COMPENSATION(5, "退款补偿"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
