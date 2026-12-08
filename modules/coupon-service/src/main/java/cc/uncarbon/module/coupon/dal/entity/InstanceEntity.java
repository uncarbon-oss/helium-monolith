package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.*;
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
import java.time.Instant;

/**
 * 券实例
 */
@TableName(value = "coupon_instance", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class InstanceEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "用户编号")
    @TableField(value = "user_no")
    private String userNo;

    @Schema(description = "母版ID")
    @TableField(value = "template_id")
    private Long templateId;

    @Schema(description = "母版版本ID")
    @TableField(value = "template_version_id")
    private Long templateVersionId;

    @Schema(description = "投放计划ID")
    @TableField(value = "plan_id")
    private Long planId;

    @Schema(description = "预算池ID（发放时确定）")
    @TableField(value = "budget_pool_id")
    private Long budgetPoolId;

    @Schema(description = "该用户在该计划下领取的第几张，从1递增")
    @TableField(value = "receive_seq")
    private Integer receiveSeq;

    @Schema(description = "发放渠道 IssueChannelEnum")
    @TableField(value = "issue_channel")
    private IssueChannelEnum issueChannel;

    @Schema(description = "发放请求号")
    @TableField(value = "issue_request_no")
    private String issueRequestNo;

    @Schema(description = "同一发放请求内的序号，从1递增")
    @TableField(value = "issue_request_seq")
    private Integer issueRequestSeq;

    @Schema(description = "券状态 CouponInstanceStatusEnum")
    @TableField(value = "status")
    private CouponInstanceStatusEnum status;

    @Schema(description = "作废原因 InvalidReasonEnum")
    @TableField(value = "invalid_reason")
    private InvalidReasonEnum invalidReason;

    @Schema(description = "优惠类型快照")
    @TableField(value = "coupon_type_snapshot")
    private CouponTypeEnum couponTypeSnapshot;

    @Schema(description = "计价节点快照")
    @TableField(value = "pricing_node_snapshot")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "叠加分组ID快照")
    @TableField(value = "stack_group_id_snapshot")
    private Long stackGroupIdSnapshot;

    @Schema(description = "面额（分）：满减额或折扣封顶")
    @TableField(value = "face_amount")
    private Long faceAmount;

    @Schema(description = "使用门槛快照（分）")
    @TableField(value = "threshold_amount_snapshot")
    private Long thresholdAmountSnapshot;

    @Schema(description = "生效时刻")
    @TableField(value = "effective_at")
    private Instant effectiveAt;

    @Schema(description = "到期时刻（已按封顶时刻截断）")
    @TableField(value = "expire_at")
    private Instant expireAt;

    @Schema(description = "完整规则快照（含范围规则），只读")
    @TableField(value = "rule_snapshot", typeHandler = JsonbTypeHandler.class)
    private String ruleSnapshot;

    @Schema(description = "补偿券对应的原券ID")
    @TableField(value = "source_instance_id")
    private Long sourceInstanceId;

    @Schema(description = "补偿券对应的原核销单ID")
    @TableField(value = "source_usage_id")
    private Long sourceUsageId;

    @Schema(description = "补偿深度 CompensationDepthEnum")
    @TableField(value = "compensation_depth")
    private CompensationDepthEnum compensationDepth;

    @Schema(description = "当前占用该券的核销单ID")
    @TableField(value = "current_usage_id")
    private Long currentUsageId;

    @Schema(description = "锁定时刻")
    @TableField(value = "locked_at")
    private Instant lockedAt;

    @Schema(description = "使用时刻")
    @TableField(value = "used_at")
    private Instant usedAt;

    @Schema(description = "过期或作废后，预算是否已释放")
    @TableField(value = "budget_released_flag")
    private YesOrNoEnum budgetReleasedFlag;

}
