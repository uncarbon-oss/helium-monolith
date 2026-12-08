package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import cc.uncarbon.module.coupon.enums.PartialRefundPolicyEnum;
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
 * 业务线
 */
@TableName(value = "coupon_biz_line")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class BizLineEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "业务线编码，开放API与Redis键使用")
    @TableField(value = "code")
    private String code;

    @Schema(description = "业务线名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "币种")
    @TableField(value = "currency")
    private String currency;

    @Schema(description = "锁券超时秒数")
    @TableField(value = "lock_timeout_seconds")
    private Integer lockTimeoutSeconds;

    @Schema(description = "部分退款默认策略 PartialRefundPolicyEnum")
    @TableField(value = "partial_refund_policy")
    private PartialRefundPolicyEnum partialRefundPolicy;

    @Schema(description = "补偿券最小面额（分），低于此值不补发")
    @TableField(value = "min_compensation_amount")
    private Long minCompensationAmount;

    @Schema(description = "兜底预算池ID，原券预算池不足时补偿券改由此池承担；NULL表示无兜底，此时不补发")
    @TableField(value = "fallback_budget_pool_id")
    private Long fallbackBudgetPoolId;

    @Schema(description = "事件回调地址")
    @TableField(value = "webhook_url")
    private String webhookUrl;

    @Schema(description = "出站事件签名使用的凭证ID，NULL表示不投递事件")
    @TableField(value = "outbound_credential_id")
    private Long outboundCredentialId;

    @Schema(description = "状态 EnabledStatusEnum")
    @TableField(value = "status")
    private EnabledStatusEnum status;

}
