package cc.uncarbon.module.coupon.model.valueobj;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 分摊明细（一张券在一个订单行上一行）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class UsageAllocationDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属核销明细ID")
    private Long usageItemId;

    @Schema(description = "业务订单行号")
    private String lineNo;

    @Schema(description = "商品编号")
    private String skuNo;

    @Schema(description = "行数量")
    private Integer quantity;

    @Schema(description = "分摊到本行的优惠额（分）")
    private Long allocatedAmount;

    @Schema(description = "累计已退数量")
    private Integer refundedQuantity;

    @Schema(description = "累计已冲回额（分）")
    private Long refundedAmount;

}
