package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.enums.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 券实例-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminInstanceUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "用户编号最长{max}位")
    @NotBlank(message = "用户编号必填")
    private String userNo;

    @Schema(description = "母版ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "母版ID必填")
    private Long templateId;

    @Schema(description = "母版版本ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "母版版本ID必填")
    private Long templateVersionId;

    @Schema(description = "投放计划ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "投放计划ID必填")
    private Long planId;

    @Schema(description = "预算池ID（发放时确定）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预算池ID（发放时确定）必填")
    private Long budgetPoolId;

    @Schema(description = "该用户在该计划下领取的第几张，从1递增", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "该用户在该计划下领取的第几张，从1递增必填")
    private Integer receiveSeq;

    @Schema(description = "发放渠道 IssueChannelEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发放渠道 IssueChannelEnum必填")
    private IssueChannelEnum issueChannel;

    @Schema(description = "发放请求号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "发放请求号最长{max}位")
    @NotBlank(message = "发放请求号必填")
    private String issueRequestNo;

    @Schema(description = "同一发放请求内的序号，从1递增", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "同一发放请求内的序号，从1递增必填")
    private Integer issueRequestSeq;

    @Schema(description = "券状态 CouponInstanceStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "券状态 CouponInstanceStatusEnum必填")
    private CouponInstanceStatusEnum status;

    @Schema(description = "作废原因 InvalidReasonEnum")
    private InvalidReasonEnum invalidReason;

    @Schema(description = "优惠类型快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "优惠类型快照必填")
    private CouponTypeEnum couponTypeSnapshot;

    @Schema(description = "计价节点快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计价节点快照必填")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "叠加分组ID快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "叠加分组ID快照必填")
    private Long stackGroupIdSnapshot;

    @Schema(description = "面额（分）：满减额或折扣封顶", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "面额（分）：满减额或折扣封顶必填")
    private Long faceAmount;

    @Schema(description = "使用门槛快照（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "使用门槛快照（分）必填")
    private Long thresholdAmountSnapshot;

    @Schema(description = "生效时刻", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生效时刻必填")
    private Instant effectiveAt;

    @Schema(description = "到期时刻（已按封顶时刻截断）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "到期时刻（已按封顶时刻截断）必填")
    private Instant expireAt;

    @Schema(description = "完整规则快照（含范围规则），只读", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "完整规则快照（含范围规则），只读必填")
    private String ruleSnapshot;

    @Schema(description = "补偿券对应的原券ID")
    private Long sourceInstanceId;

    @Schema(description = "补偿券对应的原核销单ID")
    private Long sourceUsageId;

    @Schema(description = "补偿深度 CompensationDepthEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "补偿深度必填")
    private CompensationDepthEnum compensationDepth;

    @Schema(description = "当前占用该券的核销单ID")
    private Long currentUsageId;

    @Schema(description = "锁定时刻")
    private Instant lockedAt;

    @Schema(description = "使用时刻")
    private Instant usedAt;

    @Schema(description = "过期或作废后，预算是否已释放", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "过期或作废后，预算是否已释放必填")
    private YesOrNoEnum budgetReleasedFlag;

}
