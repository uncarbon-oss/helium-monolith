package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.module.coupon.enums.PricingNodeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 核销明细（一张券一行）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageItemListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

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
