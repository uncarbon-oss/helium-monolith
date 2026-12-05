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
 * 兑换码（一码一用）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminRedeemCodeListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "所属批次ID")
    private Long batchId;

    @Schema(description = "兑换码哈希值，不存明文")
    private Bpchar codeHash;

    @Schema(description = "兑换码后N位，客服核对用")
    private Bpchar codeSuffix;

    @Schema(description = "码状态 RedeemCodeStatusEnum")
    private EnabledStatusEnum status;

    @Schema(description = "兑换用户编号")
    private String redeemedUserNo;

    @Schema(description = "兑换时刻")
    private Timestamptz redeemedAt;

    @Schema(description = "兑换得到的券实例ID")
    private Long instanceId;

}
