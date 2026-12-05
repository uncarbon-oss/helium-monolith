package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 核销单（一个订单一行）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "业务订单号")
    private String orderNo;

    @Schema(description = "用户编号")
    private String userNo;

    @Schema(description = "核销单状态 UsageStatusEnum")
    private EnabledStatusEnum status;

    @Schema(description = "商品应付基数（分），已扣单品促销，不含运费")
    private Long goodsAmount;

    @Schema(description = "运费（分），任何券不抵扣")
    private Long shippingAmount;

    @Schema(description = "券优惠合计（分）")
    private Long discountAmount;

    @Schema(description = "用券后应付（分），含运费")
    private Long payAmount;

    @Schema(description = "锁定超时时刻")
    private Timestamptz lockExpireAt;

    @Schema(description = "确认时刻")
    private Timestamptz confirmedAt;

    @Schema(description = "计价引擎版本")
    private String engineVersion;

    @Schema(description = "精简计价过程快照")
    private Jsonb pricingTrace;

    @Schema(description = "锁券入参快照（行项目与标签）")
    private Jsonb requestSnapshot;

}
