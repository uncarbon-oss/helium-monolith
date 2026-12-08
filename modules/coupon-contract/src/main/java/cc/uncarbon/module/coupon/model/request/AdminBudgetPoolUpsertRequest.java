package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.CostBearerEnum;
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
 * 预算池-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBudgetPoolUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "预算池名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 100, message = "预算池名称最长{max}位")
    @NotBlank(message = "预算池名称必填")
    private String name;

    @Schema(description = "出资方 CostBearerEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出资方 CostBearerEnum必填")
    private CostBearerEnum costBearer;

    @Schema(description = "预算总额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预算总额（分）必填")
    private Long totalAmount;

    @Schema(description = "已占用额（分），发券时占用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "已占用额（分），发券时占用必填")
    private Long reservedAmount;

    @Schema(description = "已实耗额（分），核销确认时转入", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "已实耗额（分），核销确认时转入必填")
    private Long consumedAmount;

    @Schema(description = "告警水位千分比", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警水位千分比必填")
    private Integer alertPermille;

}
