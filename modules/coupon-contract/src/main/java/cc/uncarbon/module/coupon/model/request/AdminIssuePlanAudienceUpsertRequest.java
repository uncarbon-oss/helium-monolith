package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.AudienceRuleKindEnum;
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
 * 投放计划可领人群规则-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminIssuePlanAudienceUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属投放计划ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属投放计划ID必填")
    private Long planId;

    @Schema(description = "规则类型 AudienceRuleKindEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "规则类型 AudienceRuleKindEnum必填")
    private AudienceRuleKindEnum ruleKind;

    @Schema(description = "用户分群标签，如 user_seg:new", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "用户分群标签，如 user_seg:new最长{max}位")
    @NotBlank(message = "用户分群标签，如 user_seg:new必填")
    private String tag;

}
