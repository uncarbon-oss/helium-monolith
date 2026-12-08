package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.BudgetLogTypeEnum;
import cc.uncarbon.module.coupon.enums.BudgetSourceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 预算流水（只追加）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class BudgetLogDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "预算池ID")
    private Long poolId;

    @Schema(description = "流水类型 BudgetLogTypeEnum")
    private BudgetLogTypeEnum logType;

    @Schema(description = "来源类型 BudgetSourceTypeEnum")
    private BudgetSourceTypeEnum sourceType;

    @Schema(description = "来源记录ID；人工操作为0")
    private Long sourceId;

    @Schema(description = "总额变化（分）")
    private Long totalDelta;

    @Schema(description = "占用额变化（分）")
    private Long reservedDelta;

    @Schema(description = "实耗额变化（分）")
    private Long consumedDelta;

    @Schema(description = "备注")
    private String remark;

}
