package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.RedeemCodeStatusEnum;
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
 * 兑换码（一码一用）
 */
@TableName(value = "coupon_redeem_code")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class RedeemCodeEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属批次ID")
    @TableField(value = "batch_id")
    private Long batchId;

    @Schema(description = "兑换码哈希值，不存明文")
    @TableField(value = "code_hash")
    private String codeHash;

    @Schema(description = "兑换码后N位，客服核对用")
    @TableField(value = "code_suffix")
    private String codeSuffix;

    @Schema(description = "码状态 RedeemCodeStatusEnum")
    @TableField(value = "status")
    private RedeemCodeStatusEnum status;

    @Schema(description = "兑换用户编号")
    @TableField(value = "redeemed_user_no")
    private String redeemedUserNo;

    @Schema(description = "兑换时刻")
    @TableField(value = "redeemed_at")
    private Instant redeemedAt;

    @Schema(description = "兑换得到的券实例ID")
    @TableField(value = "instance_id")
    private Long instanceId;

}
