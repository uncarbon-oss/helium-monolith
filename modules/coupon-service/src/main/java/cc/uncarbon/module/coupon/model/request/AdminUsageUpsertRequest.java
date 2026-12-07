package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.UsageStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 核销单（一个订单一行）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminUsageUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "业务订单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "业务订单号最长{max}位")
    @NotBlank(message = "业务订单号必填")
    private String orderNo;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "用户编号最长{max}位")
    @NotBlank(message = "用户编号必填")
    private String userNo;

    @Schema(description = "核销单状态 UsageStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "核销单状态 UsageStatusEnum必填")
    private UsageStatusEnum status;

    @Schema(description = "商品应付基数（分），已扣单品促销，不含运费", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "商品应付基数（分），已扣单品促销，不含运费必填")
    private Long goodsAmount;

    @Schema(description = "运费（分），任何券不抵扣", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "运费（分），任何券不抵扣必填")
    private Long shippingAmount;

    @Schema(description = "券优惠合计（分）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "券优惠合计（分）必填")
    private Long discountAmount;

    @Schema(description = "用券后应付（分），含运费", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "用券后应付（分），含运费必填")
    private Long payAmount;

    @Schema(description = "锁定超时时刻", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "锁定超时时刻必填")
    private Instant lockExpireAt;

    @Schema(description = "确认时刻")
    private Instant confirmedAt;

    @Schema(description = "计价引擎版本", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "计价引擎版本最长{max}位")
    @NotBlank(message = "计价引擎版本必填")
    private String engineVersion;

    @Schema(description = "精简计价过程快照")
    private String pricingTrace;

    @Schema(description = "锁券入参快照（行项目与标签）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "锁券入参快照（行项目与标签）必填")
    private String requestSnapshot;

}
