package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.RefundHandlingEnum;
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
 * 退款流水（一笔退款 × 一张券一行）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageRefundLogUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属核销单ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属核销单ID必填")
    private Long usageId;

    @Schema(description = "核销明细ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "核销明细ID必填")
    private Long usageItemId;

    @Schema(description = "业务退款单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "业务退款单号最长{max}位")
    @NotBlank(message = "业务退款单号必填")
    private String refundNo;

    @Schema(description = "本次冲回的券额（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "本次冲回的券额（分）必填")
    private Long refundAmount;

    @Schema(description = "处理方式 RefundHandlingEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "处理方式 RefundHandlingEnum必填")
    private RefundHandlingEnum handling;

    @Schema(description = "补偿券ID")
    private Long compensationInstanceId;

    @Schema(description = "按行明细快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "按行明细快照必填")
    private String detail;

}
