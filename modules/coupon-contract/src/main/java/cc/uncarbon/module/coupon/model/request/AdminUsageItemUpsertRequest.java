package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.PricingNodeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 核销明细（一张券一行）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageItemUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属核销单ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属核销单ID必填")
    private Long usageId;

    @Schema(description = "券实例ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "券实例ID必填")
    private Long instanceId;

    @Schema(description = "计价节点快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计价节点快照必填")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "该券在本单的优惠额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "该券在本单的优惠额（分）必填")
    private Long discountAmount;

    @Schema(description = "累计已冲回额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "累计已冲回额（分）必填")
    private Long refundedAmount;

}
