package cc.uncarbon.module.coupon.model.request;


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
 * 分摊明细（一张券在一个订单行上一行）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageAllocationUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属核销明细ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属核销明细ID必填")
    private Long usageItemId;

    @Schema(description = "业务订单行号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "业务订单行号最长{max}位")
    @NotBlank(message = "业务订单行号必填")
    private String lineNo;

    @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "商品编号最长{max}位")
    @NotBlank(message = "商品编号必填")
    private String skuNo;

    @Schema(description = "行数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "行数量必填")
    private Integer quantity;

    @Schema(description = "分摊到本行的优惠额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "分摊到本行的优惠额（分）必填")
    private Long allocatedAmount;

    @Schema(description = "累计已退数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "累计已退数量必填")
    private Integer refundedQuantity;

    @Schema(description = "累计已冲回额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "累计已冲回额（分）必填")
    private Long refundedAmount;

}
