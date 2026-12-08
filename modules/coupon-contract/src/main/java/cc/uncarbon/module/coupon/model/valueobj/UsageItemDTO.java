package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.PricingNodeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 核销明细（一张券一行）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class UsageItemDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属核销单ID")
    private Long usageId;

    @Schema(description = "券实例ID")
    private Long instanceId;

    @Schema(description = "计价节点快照")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "该券在本单的优惠额（分）")
    private Long discountAmount;

    @Schema(description = "累计已冲回额（分）")
    private Long refundedAmount;

}
