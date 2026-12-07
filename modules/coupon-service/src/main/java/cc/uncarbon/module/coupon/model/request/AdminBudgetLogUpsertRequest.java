package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.BudgetLogTypeEnum;
import cc.uncarbon.module.coupon.enums.BudgetSourceTypeEnum;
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
 * 预算流水（只追加）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBudgetLogUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "预算池ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预算池ID必填")
    private Long poolId;

    @Schema(description = "流水类型 BudgetLogTypeEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "流水类型 BudgetLogTypeEnum必填")
    private BudgetLogTypeEnum logType;

    @Schema(description = "来源类型 BudgetSourceTypeEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "来源类型 BudgetSourceTypeEnum必填")
    private BudgetSourceTypeEnum sourceType;

    @Schema(description = "来源记录ID；人工操作为0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "来源记录ID；人工操作为0必填")
    private Long sourceId;

    @Schema(description = "总额变化（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总额变化（分）必填")
    private Long totalDelta;

    @Schema(description = "占用额变化（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "占用额变化（分）必填")
    private Long reservedDelta;

    @Schema(description = "实耗额变化（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "实耗额变化（分）必填")
    private Long consumedDelta;

    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 255, message = "备注最长{max}位")
    @NotBlank(message = "备注必填")
    private String remark;

}
