package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import cc.uncarbon.module.coupon.enums.RedeemCodeKindEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 兑换码批次-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminRedeemBatchListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "投放计划ID")
    private Long planId;

    @Schema(description = "批次编号")
    private String batchSn;

    @Schema(description = "码类型 RedeemCodeKindEnum")
    private RedeemCodeKindEnum codeKind;

    @Schema(description = "通用口令明文，一码一用时为NULL")
    private String sharedCode;

    @Schema(description = "码数量；通用口令为可兑换总次数")
    private Integer quantity;

    @Schema(description = "每人在本批次最多成功兑换次数")
    private Integer perUserSuccessLimit;

    @Schema(description = "状态 EnabledStatusEnum")
    private EnabledStatusEnum status;

}
