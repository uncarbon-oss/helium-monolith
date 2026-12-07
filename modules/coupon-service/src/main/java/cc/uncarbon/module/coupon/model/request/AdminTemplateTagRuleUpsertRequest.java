package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.TagRuleKindEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 母版版本适用范围规则-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminTemplateTagRuleUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属母版版本ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属母版版本ID必填")
    private Long versionId;

    @Schema(description = "规则类型 TagRuleKindEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "规则类型 TagRuleKindEnum必填")
    private TagRuleKindEnum ruleKind;

    @Schema(description = "标签，如 cat:fresh、act:double11", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "标签，如 cat:fresh、act:double11最长{max}位")
    @NotBlank(message = "标签，如 cat:fresh、act:double11必填")
    private String tag;

}
