package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 分摊明细（一张券在一个订单行上一行）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageAllocationListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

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
