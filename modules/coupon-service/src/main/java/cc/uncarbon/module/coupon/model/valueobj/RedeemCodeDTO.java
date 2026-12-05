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
 * 兑换码（一码一用）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class RedeemCodeDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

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
