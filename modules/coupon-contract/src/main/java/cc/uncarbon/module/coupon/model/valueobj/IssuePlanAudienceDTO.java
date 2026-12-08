package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.AudienceRuleKindEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 投放计划可领人群规则
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class IssuePlanAudienceDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属投放计划ID")
    private Long planId;

    @Schema(description = "规则类型 AudienceRuleKindEnum")
    private AudienceRuleKindEnum ruleKind;

    @Schema(description = "用户分群标签，如 user_seg:new")
    private String tag;

}
