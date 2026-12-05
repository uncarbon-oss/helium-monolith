package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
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
 * 分摊明细（一张券在一个订单行上一行）
 */
@TableName(value = "coupon_usage_allocation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class UsageAllocationEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属核销明细ID")
    @TableField(value = "usage_item_id")
    private Long usageItemId;

    @Schema(description = "业务订单行号")
    @TableField(value = "line_no")
    private String lineNo;

    @Schema(description = "商品编号")
    @TableField(value = "sku_no")
    private String skuNo;

    @Schema(description = "行数量")
    @TableField(value = "quantity")
    private Integer quantity;

    @Schema(description = "分摊到本行的优惠额（分）")
    @TableField(value = "allocated_amount")
    private Long allocatedAmount;

    @Schema(description = "累计已退数量")
    @TableField(value = "refunded_quantity")
    private Integer refundedQuantity;

    @Schema(description = "累计已冲回额（分）")
    @TableField(value = "refunded_amount")
    private Long refundedAmount;

}
