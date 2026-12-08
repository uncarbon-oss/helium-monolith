package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.module.coupon.enums.CostBearerEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 预算池-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBudgetPoolListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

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
