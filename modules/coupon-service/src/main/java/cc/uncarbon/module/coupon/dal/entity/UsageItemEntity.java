package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.enums.PricingNodeEnum;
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
 * 核销明细（一张券一行）
 */
@TableName(value = "coupon_usage_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class UsageItemEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属核销单ID")
    @TableField(value = "usage_id")
    private Long usageId;

    @Schema(description = "券实例ID")
    @TableField(value = "instance_id")
    private Long instanceId;

    @Schema(description = "计价节点快照")
    @TableField(value = "pricing_node_snapshot")
    private PricingNodeEnum pricingNodeSnapshot;

    @Schema(description = "该券在本单的优惠额（分）")
    @TableField(value = "discount_amount")
    private Long discountAmount;

    @Schema(description = "累计已冲回额（分）")
    @TableField(value = "refunded_amount")
    private Long refundedAmount;

}
