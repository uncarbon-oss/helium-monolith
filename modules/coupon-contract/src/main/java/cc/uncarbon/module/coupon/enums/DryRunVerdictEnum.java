package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 校验链 dry-run 单步结论
 */
@EnumDict(name = "dry-run结论")
@Getter
@AllArgsConstructor
public enum DryRunVerdictEnum implements BaseEnum<Integer> {

    PASS(1, "通过"),
    WARN(2, "警告"),
    FAIL(3, "失败"),
    SKIPPED(4, "跳过"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
