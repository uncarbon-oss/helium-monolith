package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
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
 * 业务线-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBizLineUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "业务线编码，开放API与Redis键使用", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "业务线编码，开放API与Redis键使用最长{max}位")
    @NotBlank(message = "业务线编码，开放API与Redis键使用必填")
    private String code;

    @Schema(description = "业务线名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "业务线名称最长{max}位")
    @NotBlank(message = "业务线名称必填")
    private String name;

    @Schema(description = "币种", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "币种必填")
    private String currency;

    @Schema(description = "锁券超时秒数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "锁券超时秒数必填")
    private Integer lockTimeoutSeconds;

    @Schema(description = "部分退款默认策略 PartialRefundPolicyEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "部分退款默认策略 PartialRefundPolicyEnum必填")
    private Integer partialRefundPolicy;

    @Schema(description = "补偿券最小面额（分），低于此值不补发", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "补偿券最小面额（分），低于此值不补发必填")
    private Long minCompensationAmount;

    @Schema(description = "兜底预算池ID，原券预算池不足时补偿券改由此池承担；NULL表示无兜底，此时不补发")
    private Long fallbackBudgetPoolId;

    @Schema(description = "事件回调地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 500, message = "事件回调地址最长{max}位")
    @NotBlank(message = "事件回调地址必填")
    private String webhookUrl;

    @Schema(description = "状态 EnabledStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "状态 EnabledStatusEnum必填")
    private EnabledStatusEnum status;

}
