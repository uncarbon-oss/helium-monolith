package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.AudienceRuleKindEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * 投放计划可领人群规则
 */
@TableName(value = "coupon_issue_plan_audience")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class IssuePlanAudienceEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属投放计划ID")
    @TableField(value = "plan_id")
    private Long planId;

    @Schema(description = "规则类型 AudienceRuleKindEnum")
    @TableField(value = "rule_kind")
    private AudienceRuleKindEnum ruleKind;

    @Schema(description = "用户分群标签，如 user_seg:new")
    @TableField(value = "tag")
    private String tag;

}
