package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * outbox事件投递状态
 */
@EnumDict(name = "事件投递状态")
@Getter
@AllArgsConstructor
public enum OutboxStatusEnum implements BaseEnum<Integer> {

    PENDING(1, "待投递"),
    SENT(2, "已投递"),
    DEAD(3, "死信"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
