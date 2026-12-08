package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.RedeemCodeStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 兑换码（一码一用）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminRedeemCodeUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属批次ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属批次ID必填")
    private Long batchId;

    @Schema(description = "兑换码哈希值，不存明文", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "兑换码哈希值，不存明文必填")
    private String codeHash;

    @Schema(description = "兑换码后N位，客服核对用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "兑换码后N位，客服核对用必填")
    private String codeSuffix;

    @Schema(description = "码状态 RedeemCodeStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "码状态 RedeemCodeStatusEnum必填")
    private RedeemCodeStatusEnum status;

    @Schema(description = "兑换用户编号")
    @Size(max = 64, message = "兑换用户编号最长{max}位")
    private String redeemedUserNo;

    @Schema(description = "兑换时刻")
    private Instant redeemedAt;

    @Schema(description = "兑换得到的券实例ID")
    private Long instanceId;

}
