package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 业务线-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminBizLineListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "业务线编码，开放API与Redis键使用")
    private String code;

    @Schema(description = "业务线名称")
    private String name;

    @Schema(description = "币种")
    private String currency;

    @Schema(description = "锁券超时秒数")
    private Integer lockTimeoutSeconds;

    @Schema(description = "部分退款默认策略 PartialRefundPolicyEnum")
    private Integer partialRefundPolicy;

    @Schema(description = "补偿券最小面额（分），低于此值不补发")
    private Long minCompensationAmount;

    @Schema(description = "兜底预算池ID，原券预算池不足时补偿券改由此池承担；NULL表示无兜底，此时不补发")
    private Long fallbackBudgetPoolId;

    @Schema(description = "事件回调地址")
    private String webhookUrl;

    @Schema(description = "状态 EnabledStatusEnum")
    private EnabledStatusEnum status;

}
