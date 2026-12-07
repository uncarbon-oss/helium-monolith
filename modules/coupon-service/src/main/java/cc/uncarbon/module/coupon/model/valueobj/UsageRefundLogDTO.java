package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.RefundHandlingEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 退款流水（一笔退款 × 一张券一行）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class UsageRefundLogDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属核销单ID")
    private Long usageId;

    @Schema(description = "核销明细ID")
    private Long usageItemId;

    @Schema(description = "业务退款单号")
    private String refundNo;

    @Schema(description = "本次冲回的券额（分）")
    private Long refundAmount;

    @Schema(description = "处理方式 RefundHandlingEnum")
    private RefundHandlingEnum handling;

    @Schema(description = "补偿券ID")
    private Long compensationInstanceId;

    @Schema(description = "按行明细快照")
    private String detail;

}
