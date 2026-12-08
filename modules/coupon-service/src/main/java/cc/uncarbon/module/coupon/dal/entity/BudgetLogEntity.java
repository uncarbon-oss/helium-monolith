package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.BudgetLogTypeEnum;
import cc.uncarbon.module.coupon.enums.BudgetSourceTypeEnum;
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
 * 预算流水（只追加）
 */
@TableName(value = "coupon_budget_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class BudgetLogEntity extends AbstractTenantGenericEntity {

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

    @Schema(description = "预算池ID")
    @TableField(value = "pool_id")
    private Long poolId;

    @Schema(description = "流水类型 BudgetLogTypeEnum")
    @TableField(value = "log_type")
    private BudgetLogTypeEnum logType;

    @Schema(description = "来源类型 BudgetSourceTypeEnum")
    @TableField(value = "source_type")
    private BudgetSourceTypeEnum sourceType;

    @Schema(description = "来源记录ID；人工操作为0")
    @TableField(value = "source_id")
    private Long sourceId;

    @Schema(description = "总额变化（分）")
    @TableField(value = "total_delta")
    private Long totalDelta;

    @Schema(description = "占用额变化（分）")
    @TableField(value = "reserved_delta")
    private Long reservedDelta;

    @Schema(description = "实耗额变化（分）")
    @TableField(value = "consumed_delta")
    private Long consumedDelta;

    @Schema(description = "备注")
    @TableField(value = "remark")
    private String remark;

}
