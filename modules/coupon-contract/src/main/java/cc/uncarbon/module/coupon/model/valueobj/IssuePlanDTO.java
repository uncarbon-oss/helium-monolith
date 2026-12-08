package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.IssueChannelEnum;
import cc.uncarbon.module.coupon.enums.IssuePlanStatusEnum;
import cc.uncarbon.module.coupon.enums.ReceivePeriodEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 投放计划
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class IssuePlanDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "计划编号")
    private String planSn;

    @Schema(description = "计划名称")
    private String name;

    @Schema(description = "母版ID")
    private Long templateId;

    @Schema(description = "锁定的母版版本ID")
    private Long templateVersionId;

    @Schema(description = "发放渠道 IssueChannelEnum")
    private IssueChannelEnum issueChannel;

    @Schema(description = "计划状态 IssuePlanStatusEnum")
    private IssuePlanStatusEnum status;

    @Schema(description = "发放开始时刻（含）")
    private Instant startAt;

    @Schema(description = "发放结束时刻（不含）")
    private Instant endAt;

    @Schema(description = "计划总量")
    private Long totalQuantity;

    @Schema(description = "已发放数量")
    private Long issuedQuantity;

    @Schema(description = "每人总限领，0=不限")
    private Integer perUserTotalLimit;

    @Schema(description = "周期限领周期 ReceivePeriodEnum")
    private ReceivePeriodEnum receivePeriod;

    @Schema(description = "每人每周期限领，0=不限")
    private Integer perUserPeriodLimit;

    @Schema(description = "同一用户两次领取的最小间隔秒数")
    private Integer cooldownSeconds;

    @Schema(description = "预算池ID")
    private Long budgetPoolId;

    @Schema(description = "提交审核人")
    private Long submittedBy;

    @Schema(description = "提交审核时刻")
    private Instant submittedAt;

    @Schema(description = "审核人")
    private Long reviewedBy;

    @Schema(description = "审核时刻")
    private Instant reviewedAt;

    @Schema(description = "乐观锁版本号")
    private Integer revision;

}
