package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 开放API幂等记录处理状态
 */
@EnumDict(name = "幂等处理状态")
@Getter
@AllArgsConstructor
public enum IdempotentStatusEnum implements BaseEnum<Integer> {

    PROCESSING(1, "处理中"),
    SUCCEEDED(2, "成功"),
    FAILED_RETRYABLE(3, "失败可重试"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
