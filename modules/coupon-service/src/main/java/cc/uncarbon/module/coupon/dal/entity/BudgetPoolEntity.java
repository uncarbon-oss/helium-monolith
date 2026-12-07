package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.CostBearerEnum;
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

/**
 * 预算池
 */
@TableName(value = "coupon_budget_pool")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class BudgetPoolEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "预算池名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "出资方 CostBearerEnum")
    @TableField(value = "cost_bearer")
    private CostBearerEnum costBearer;

    @Schema(description = "预算总额（分）")
    @TableField(value = "total_amount")
    private Long totalAmount;

    @Schema(description = "已占用额（分），发券时占用")
    @TableField(value = "reserved_amount")
    private Long reservedAmount;

    @Schema(description = "已实耗额（分），核销确认时转入")
    @TableField(value = "consumed_amount")
    private Long consumedAmount;

    @Schema(description = "告警水位千分比")
    @TableField(value = "alert_permille")
    private Integer alertPermille;

}
