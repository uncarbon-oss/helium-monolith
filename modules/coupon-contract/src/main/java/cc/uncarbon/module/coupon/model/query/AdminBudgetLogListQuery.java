package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.module.coupon.enums.BudgetLogTypeEnum;
import cc.uncarbon.module.coupon.enums.BudgetSourceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 预算流水（只追加）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBudgetLogListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "预算池ID")
    private Long poolId;

    @Schema(description = "流水类型 BudgetLogTypeEnum")
    private BudgetLogTypeEnum logType;

    @Schema(description = "来源类型 BudgetSourceTypeEnum")
    private BudgetSourceTypeEnum sourceType;

    @Schema(description = "来源记录ID；人工操作为0")
    private Long sourceId;

    @Schema(description = "总额变化（分）")
    private Long totalDelta;

    @Schema(description = "占用额变化（分）")
    private Long reservedDelta;

    @Schema(description = "实耗额变化（分）")
    private Long consumedDelta;

    @Schema(description = "备注")
    private String remark;

}
