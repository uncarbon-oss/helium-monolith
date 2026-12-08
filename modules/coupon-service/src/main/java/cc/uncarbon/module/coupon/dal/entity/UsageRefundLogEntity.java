package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.RefundHandlingEnum;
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
 * 退款流水（一笔退款 × 一张券一行）
 */
@TableName(value = "coupon_usage_refund_log", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class UsageRefundLogEntity extends AbstractTenantGenericEntity {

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

    @Schema(description = "所属核销单ID")
    @TableField(value = "usage_id")
    private Long usageId;

    @Schema(description = "核销明细ID")
    @TableField(value = "usage_item_id")
    private Long usageItemId;

    @Schema(description = "业务退款单号")
    @TableField(value = "refund_no")
    private String refundNo;

    @Schema(description = "本次冲回的券额（分）")
    @TableField(value = "refund_amount")
    private Long refundAmount;

    @Schema(description = "处理方式 RefundHandlingEnum")
    @TableField(value = "handling")
    private RefundHandlingEnum handling;

    @Schema(description = "补偿券ID")
    @TableField(value = "compensation_instance_id")
    private Long compensationInstanceId;

    @Schema(description = "按行明细快照")
    @TableField(value = "detail", typeHandler = JsonbTypeHandler.class)
    private String detail;

}
