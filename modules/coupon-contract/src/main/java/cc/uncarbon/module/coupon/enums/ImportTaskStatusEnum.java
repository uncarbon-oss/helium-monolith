package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 批量导入发放任务状态
 */
@EnumDict(name = "导入任务状态")
@Getter
@AllArgsConstructor
public enum ImportTaskStatusEnum implements BaseEnum<Integer> {

    DONE(200, "已完成"),
    PENDING(1, "待处理"),
    PROCESSING(2, "处理中"),
    FAILED(3, "失败"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
