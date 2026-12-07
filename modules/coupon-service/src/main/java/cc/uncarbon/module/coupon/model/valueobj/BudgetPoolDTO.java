package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.module.coupon.enums.CostBearerEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 预算池
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class BudgetPoolDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "预算池名称")
    private String name;

    @Schema(description = "出资方 CostBearerEnum")
    private CostBearerEnum costBearer;

    @Schema(description = "预算总额（分）")
    private Long totalAmount;

    @Schema(description = "已占用额（分），发券时占用")
    private Long reservedAmount;

    @Schema(description = "已实耗额（分），核销确认时转入")
    private Long consumedAmount;

    @Schema(description = "告警水位千分比")
    private Integer alertPermille;

}
