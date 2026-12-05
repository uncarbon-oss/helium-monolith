package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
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
 * 投放计划-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminIssuePlanUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "计划编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "计划编号最长{max}位")
    @NotBlank(message = "计划编号必填")
    private String planSn;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 100, message = "计划名称最长{max}位")
    @NotBlank(message = "计划名称必填")
    private String name;

    @Schema(description = "母版ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "母版ID必填")
    private Long templateId;

    @Schema(description = "锁定的母版版本ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "锁定的母版版本ID必填")
    private Long templateVersionId;

    @Schema(description = "发放渠道 IssueChannelEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发放渠道 IssueChannelEnum必填")
    private Integer issueChannel;

    @Schema(description = "计划状态 IssuePlanStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划状态 IssuePlanStatusEnum必填")
    private EnabledStatusEnum status;

    @Schema(description = "发放开始时刻（含）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发放开始时刻（含）必填")
    private Timestamptz startAt;

    @Schema(description = "发放结束时刻（不含）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发放结束时刻（不含）必填")
    private Timestamptz endAt;

    @Schema(description = "计划总量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划总量必填")
    private Long totalQuantity;

    @Schema(description = "已发放数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "已发放数量必填")
    private Long issuedQuantity;

    @Schema(description = "每人总限领，0=不限", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "每人总限领，0=不限必填")
    private Integer perUserTotalLimit;

    @Schema(description = "周期限领周期 ReceivePeriodEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "周期限领周期 ReceivePeriodEnum必填")
    private Integer receivePeriod;

    @Schema(description = "每人每周期限领，0=不限", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "每人每周期限领，0=不限必填")
    private Integer perUserPeriodLimit;

    @Schema(description = "同一用户两次领取的最小间隔秒数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "同一用户两次领取的最小间隔秒数必填")
    private Integer cooldownSeconds;

    @Schema(description = "预算池ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预算池ID必填")
    private Long budgetPoolId;

    @Schema(description = "提交审核人")
    private Long submittedBy;

    @Schema(description = "提交审核时刻")
    private Timestamptz submittedAt;

    @Schema(description = "审核人")
    private Long reviewedBy;

    @Schema(description = "审核时刻")
    private Timestamptz reviewedAt;

    @Schema(description = "乐观锁版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "乐观锁版本号必填")
    private Integer revision;

}
