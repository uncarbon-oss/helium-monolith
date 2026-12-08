package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.TagRuleKindEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 母版版本适用范围规则
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TemplateTagRuleDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属母版版本ID")
    private Long versionId;

    @Schema(description = "规则类型 TagRuleKindEnum")
    private TagRuleKindEnum ruleKind;

    @Schema(description = "标签，如 cat:fresh、act:double11")
    private String tag;

}
