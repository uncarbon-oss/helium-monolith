package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.IssueChannelEnum;
import cc.uncarbon.module.coupon.enums.IssuePlanStatusEnum;
import cc.uncarbon.module.coupon.enums.ReceivePeriodEnum;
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
 * 投放计划
 */
@TableName(value = "coupon_issue_plan")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class IssuePlanEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "计划编号")
    @TableField(value = "plan_sn")
    private String planSn;

    @Schema(description = "计划名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "母版ID")
    @TableField(value = "template_id")
    private Long templateId;

    @Schema(description = "锁定的母版版本ID")
    @TableField(value = "template_version_id")
    private Long templateVersionId;

    @Schema(description = "待审的切换目标版本ID；仅在切换待审状态下有值，审批通过后写入template_version_id并清空")
    @TableField(value = "pending_template_version_id")
    private Long pendingTemplateVersionId;

    @Schema(description = "发放渠道 IssueChannelEnum")
    @TableField(value = "issue_channel")
    private IssueChannelEnum issueChannel;

    @Schema(description = "计划状态 IssuePlanStatusEnum")
    @TableField(value = "status")
    private IssuePlanStatusEnum status;

    @Schema(description = "发放开始时刻（含）")
    @TableField(value = "start_at")
    private Instant startAt;

    @Schema(description = "发放结束时刻（不含）")
    @TableField(value = "end_at")
    private Instant endAt;

    @Schema(description = "计划总量")
    @TableField(value = "total_quantity")
    private Long totalQuantity;

    @Schema(description = "已发放数量")
    @TableField(value = "issued_quantity")
    private Long issuedQuantity;

    @Schema(description = "每人总限领，0=不限")
    @TableField(value = "per_user_total_limit")
    private Integer perUserTotalLimit;

    @Schema(description = "周期限领周期 ReceivePeriodEnum")
    @TableField(value = "receive_period")
    private ReceivePeriodEnum receivePeriod;

    @Schema(description = "每人每周期限领，0=不限")
    @TableField(value = "per_user_period_limit")
    private Integer perUserPeriodLimit;

    @Schema(description = "同一用户两次领取的最小间隔秒数")
    @TableField(value = "cooldown_seconds")
    private Integer cooldownSeconds;

    @Schema(description = "预算池ID")
    @TableField(value = "budget_pool_id")
    private Long budgetPoolId;

    @Schema(description = "提交审核人")
    @TableField(value = "submitted_by")
    private Long submittedBy;

    @Schema(description = "提交审核时刻")
    @TableField(value = "submitted_at")
    private Instant submittedAt;

    @Schema(description = "审核人")
    @TableField(value = "reviewed_by")
    private Long reviewedBy;

    @Schema(description = "审核时刻")
    @TableField(value = "reviewed_at")
    private Instant reviewedAt;

    @Schema(description = "乐观锁版本号")
    @TableField(value = "revision")
    private Integer revision;

}
