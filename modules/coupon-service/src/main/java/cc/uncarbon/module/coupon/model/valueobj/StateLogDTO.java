package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 状态变更流水（只记资金相关与异常流转）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class StateLogDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "状态机编码，如 coupon_instance、issue_plan")
    private String machineCode;

    @Schema(description = "实体ID")
    private Long entityId;

    @Schema(description = "原状态值")
    private EnabledStatusEnum fromStatus;

    @Schema(description = "新状态值")
    private EnabledStatusEnum toStatus;

    @Schema(description = "触发事件，如 CONFIRM、APPROVE")
    private String eventCode;

    @Schema(description = "关联单号：order_no、refund_no或request_no")
    private String bizNo;

    @Schema(description = "备注，如审核意见")
    private String remark;

}
