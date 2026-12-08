package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.UsageStatusEnum;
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
 * 核销单（一个订单一行）
 */
@TableName(value = "coupon_usage", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class UsageEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "业务订单号")
    @TableField(value = "order_no")
    private String orderNo;

    @Schema(description = "用户编号")
    @TableField(value = "user_no")
    private String userNo;

    @Schema(description = "核销单状态 UsageStatusEnum")
    @TableField(value = "status")
    private UsageStatusEnum status;

    @Schema(description = "同一订单的第几次锁券，从1递增；超时释放后重新锁定时新建一行并递增")
    @TableField(value = "lock_seq")
    private Integer lockSeq;

    @Schema(description = "商品应付基数（分），已扣单品促销，不含运费")
    @TableField(value = "goods_amount")
    private Long goodsAmount;

    @Schema(description = "运费（分），任何券不抵扣")
    @TableField(value = "shipping_amount")
    private Long shippingAmount;

    @Schema(description = "券优惠合计（分）")
    @TableField(value = "discount_amount")
    private Long discountAmount;

    @Schema(description = "用券后应付（分），含运费")
    @TableField(value = "pay_amount")
    private Long payAmount;

    @Schema(description = "锁定超时时刻")
    @TableField(value = "lock_expire_at")
    private Instant lockExpireAt;

    @Schema(description = "确认时刻")
    @TableField(value = "confirmed_at")
    private Instant confirmedAt;

    @Schema(description = "计价引擎版本")
    @TableField(value = "engine_version")
    private String engineVersion;

    @Schema(description = "精简计价过程快照")
    @TableField(value = "pricing_trace", typeHandler = JsonbTypeHandler.class)
    private String pricingTrace;

    @Schema(description = "锁券入参快照（行项目与标签）")
    @TableField(value = "request_snapshot", typeHandler = JsonbTypeHandler.class)
    private String requestSnapshot;

}
