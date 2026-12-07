package cc.uncarbon.module.coupon.enums;

import cc.uncarbon.framework.helium.base.enums.BaseEnum;
import cc.uncarbon.module.commons.enumdict.EnumDict;
import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * 母版版本状态：草稿 / 待审核 / 已发布（只读）/ 已退役 / 已作废
 */
@EnumDict(name = "母版版本状态")
@Getter
@AllArgsConstructor
public enum TemplateVersionStatusEnum implements BaseEnum<Integer> {

    DRAFT(1, "草稿"),
    PENDING_REVIEW(2, "待审核"),
    PUBLISHED(3, "已发布"),
    RETIRED(4, "已退役"),
    DISCARDED(5, "已作废"),


    ;@EnumValue
    private final Integer value;
    private final String label;

}
