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
public enum DryRunVerdictEnum implements BaseEnum<String> {

    PASS("pass", "通过"),
    FAIL("fail", "失败"),
    WARN("warn", "警告"),
    SKIP("skip", "跳过"),


    ;@EnumValue
    private final String value;
    private final String label;

}
