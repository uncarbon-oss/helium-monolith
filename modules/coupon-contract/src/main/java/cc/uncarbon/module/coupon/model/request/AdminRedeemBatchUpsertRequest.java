package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import cc.uncarbon.module.coupon.enums.RedeemCodeKindEnum;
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
 * 兑换码批次-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminRedeemBatchUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "投放计划ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "投放计划ID必填")
    private Long planId;

    @Schema(description = "批次编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "批次编号最长{max}位")
    @NotBlank(message = "批次编号必填")
    private String batchSn;

    @Schema(description = "码类型 RedeemCodeKindEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "码类型 RedeemCodeKindEnum必填")
    private RedeemCodeKindEnum codeKind;

    @Schema(description = "通用口令明文，一码一用时为NULL")
    @Size(max = 32, message = "通用口令明文，一码一用时为NULL最长{max}位")
    private String sharedCode;

    @Schema(description = "码数量；通用口令为可兑换总次数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "码数量；通用口令为可兑换总次数必填")
    private Integer quantity;

    @Schema(description = "每人在本批次最多成功兑换次数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "每人在本批次最多成功兑换次数必填")
    private Integer perUserSuccessLimit;

    @Schema(description = "状态 EnabledStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "状态 EnabledStatusEnum必填")
    private EnabledStatusEnum status;

}
