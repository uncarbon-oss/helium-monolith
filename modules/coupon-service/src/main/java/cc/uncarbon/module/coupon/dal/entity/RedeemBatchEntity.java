package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import cc.uncarbon.module.coupon.enums.RedeemCodeKindEnum;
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
 * 兑换码批次
 */
@TableName(value = "coupon_redeem_batch")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class RedeemBatchEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "投放计划ID")
    @TableField(value = "plan_id")
    private Long planId;

    @Schema(description = "批次编号")
    @TableField(value = "batch_sn")
    private String batchSn;

    @Schema(description = "码类型 RedeemCodeKindEnum")
    @TableField(value = "code_kind")
    private RedeemCodeKindEnum codeKind;

    @Schema(description = "通用口令明文，一码一用时为NULL")
    @TableField(value = "shared_code")
    private String sharedCode;

    @Schema(description = "码数量；通用口令为可兑换总次数")
    @TableField(value = "quantity")
    private Integer quantity;

    @Schema(description = "每人在本批次最多成功兑换次数")
    @TableField(value = "per_user_success_limit")
    private Integer perUserSuccessLimit;

    @Schema(description = "状态 EnabledStatusEnum")
    @TableField(value = "status")
    private EnabledStatusEnum status;

}
