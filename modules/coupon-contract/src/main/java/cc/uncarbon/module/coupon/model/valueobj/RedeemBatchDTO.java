package cc.uncarbon.module.coupon.model.valueobj;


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
 * 兑换码批次
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class RedeemBatchDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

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
