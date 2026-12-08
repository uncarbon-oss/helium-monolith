package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.enums.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 券实例-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminInstanceListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "用户编号")
    private String userNo;

    @Schema(description = "母版ID")
    private Long templateId;

    @Schema(description = "母版版本ID")
    private Long templateVersionId;

    @Schema(description = "投放计划ID")
    private Long planId;

    @Schema(description = "预算池ID（发放时确定）")
    private Long budgetPoolId;

    @Schema(description = "该用户在该计划下领取的第几张，从1递增")
    private Integer receiveSeq;

    @Schema(description = "发放渠道 IssueChannelEnum")
    private IssueChannelEnum issueChannel;

    @Schema(description = "发放请求号")
    private String issueRequestNo;

    @Schema(description = "同一发放请求内的序号，从1递增")
    private Integer issueRequestSeq;

    @Schema(description = "券状态 CouponInstanceStatusEnum")
    private CouponInstanceStatusEnum status;

    @Schema(description = "作废原因 InvalidReasonEnum")
    private InvalidReasonEnum invalidReason;

    @Schema(description = "优惠类型快照")
    private CouponTypeEnum couponTypeSnapshot;

    @Schema(description = "计价节点快照")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "叠加分组ID快照")
    private Long stackGroupIdSnapshot;

    @Schema(description = "面额（分）：满减额或折扣封顶")
    private Long faceAmount;

    @Schema(description = "使用门槛快照（分）")
    private Long thresholdAmountSnapshot;

    @Schema(description = "生效时刻")
    private Instant effectiveAt;

    @Schema(description = "到期时刻（已按封顶时刻截断）")
    private Instant expireAt;

    @Schema(description = "完整规则快照（含范围规则），只读")
    private String ruleSnapshot;

    @Schema(description = "补偿券对应的原券ID")
    private Long sourceInstanceId;

    @Schema(description = "补偿券对应的原核销单ID")
    private Long sourceUsageId;

    @Schema(description = "补偿深度 CompensationDepthEnum")
    private CompensationDepthEnum compensationDepth;

    @Schema(description = "当前占用该券的核销单ID")
    private Long currentUsageId;

    @Schema(description = "锁定时刻")
    private Instant lockedAt;

    @Schema(description = "使用时刻")
    private Instant usedAt;

    @Schema(description = "过期或作废后，预算是否已释放")
    private YesOrNoEnum budgetReleasedFlag;

}
