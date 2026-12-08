package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.time.Instant;

/**
 * 状态变更流水（只记资金相关与异常流转）
 */
@TableName(value = "coupon_state_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class StateLogEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    // 禁用更新
    @TableField(exist = false)
    private Instant updatedAt;
    @TableField(exist = false)
    private Long updatedBy;

    @Schema(description = "状态机编码，如 coupon_instance、issue_plan")
    @TableField(value = "machine_code")
    private String machineCode;

    @Schema(description = "实体ID")
    @TableField(value = "entity_id")
    private Long entityId;

    @Schema(description = "原状态值")
    @TableField(value = "from_status")
    private Integer fromStatus;

    @Schema(description = "新状态值")
    @TableField(value = "to_status")
    private Integer toStatus;

    @Schema(description = "触发事件，如 CONFIRM、APPROVE")
    @TableField(value = "event_code")
    private String eventCode;

    @Schema(description = "关联单号：order_no、refund_no或request_no")
    @TableField(value = "biz_no")
    private String bizNo;

    @Schema(description = "备注，如审核意见")
    @TableField(value = "remark")
    private String remark;

}
