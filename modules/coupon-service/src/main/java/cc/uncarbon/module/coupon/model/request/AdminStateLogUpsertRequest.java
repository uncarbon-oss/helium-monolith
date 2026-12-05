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
 * 状态变更流水（只记资金相关与异常流转）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminStateLogUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "状态机编码，如 coupon_instance、issue_plan", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "状态机编码，如 coupon_instance、issue_plan最长{max}位")
    @NotBlank(message = "状态机编码，如 coupon_instance、issue_plan必填")
    private String machineCode;

    @Schema(description = "实体ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "实体ID必填")
    private Long entityId;

    @Schema(description = "原状态值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "原状态值必填")
    private EnabledStatusEnum fromStatus;

    @Schema(description = "新状态值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "新状态值必填")
    private EnabledStatusEnum toStatus;

    @Schema(description = "触发事件，如 CONFIRM、APPROVE", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "触发事件，如 CONFIRM、APPROVE最长{max}位")
    @NotBlank(message = "触发事件，如 CONFIRM、APPROVE必填")
    private String eventCode;

    @Schema(description = "关联单号：order_no、refund_no或request_no", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "关联单号：order_no、refund_no或request_no最长{max}位")
    @NotBlank(message = "关联单号：order_no、refund_no或request_no必填")
    private String bizNo;

    @Schema(description = "备注，如审核意见", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 500, message = "备注，如审核意见最长{max}位")
    @NotBlank(message = "备注，如审核意见必填")
    private String remark;

}
