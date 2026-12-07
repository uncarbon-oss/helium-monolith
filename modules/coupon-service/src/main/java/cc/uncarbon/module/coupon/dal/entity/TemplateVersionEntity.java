package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.*;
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
 * 优惠券母版版本（发布后只读）
 */
@TableName(value = "coupon_template_version", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class TemplateVersionEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属母版ID")
    @TableField(value = "template_id")
    private Long templateId;

    @Schema(description = "版本序号，母版内从1递增")
    @TableField(value = "version_index")
    private Integer versionIndex;

    @Schema(description = "版本状态 TemplateVersionStatusEnum")
    @TableField(value = "status")
    private TemplateVersionStatusEnum status;

    @Schema(description = "优惠类型 CouponTypeEnum")
    @TableField(value = "coupon_type")
    private CouponTypeEnum couponType;

    @Schema(description = "使用门槛（分）")
    @TableField(value = "threshold_amount")
    private Long thresholdAmount;

    @Schema(description = "满减额（分），满减券必填")
    @TableField(value = "discount_amount")
    private Long discountAmount;

    @Schema(description = "折扣率千分比，800表示8折，折扣券必填")
    @TableField(value = "discount_rate_permille")
    private Integer discountRatePermille;

    @Schema(description = "折扣封顶（分），折扣券必填")
    @TableField(value = "max_discount_amount")
    private Long maxDiscountAmount;

    @Schema(description = "用券后最低实付（分）")
    @TableField(value = "min_pay_amount")
    private Long minPayAmount;

    @Schema(description = "允许0元单：0=否 1=是（需白名单权限）")
    @TableField(value = "allow_zero_pay_flag")
    private YesOrNoEnum allowZeroPayFlag;

    @Schema(description = "发放时指定面额：0=否 1=是（仅系统补偿母版）")
    @TableField(value = "dynamic_face_value_flag")
    private YesOrNoEnum dynamicFaceValueFlag;

    @Schema(description = "有效期模式 ValidityModeEnum")
    @TableField(value = "validity_mode")
    private ValidityModeEnum validityMode;

    @Schema(description = "固定日期开始时刻")
    @TableField(value = "valid_start_at")
    private Instant validStartAt;

    @Schema(description = "固定日期结束时刻；两者取早模式下为封顶时刻")
    @TableField(value = "valid_end_at")
    private Instant validEndAt;

    @Schema(description = "领取后N的N")
    @TableField(value = "relative_value")
    private Integer relativeValue;

    @Schema(description = "领取后N的单位 ValidityUnitEnum")
    @TableField(value = "relative_unit")
    private ValidityUnitEnum relativeUnit;

    @Schema(description = "日语义 DayBoundaryEnum")
    @TableField(value = "day_boundary")
    private DayBoundaryEnum dayBoundary;

    @Schema(description = "领取后延迟生效秒数")
    @TableField(value = "effective_delay_seconds")
    private Integer effectiveDelaySeconds;

    @Schema(description = "计价节点 PricingNodeEnum")
    @TableField(value = "pricing_node")
    private PricingNodeEnum pricingNode;

    @Schema(description = "叠加分组ID")
    @TableField(value = "stack_group_id")
    private Long stackGroupId;

    @Schema(description = "同母版每单最多使用张数")
    @TableField(value = "self_stack_max")
    private Integer selfStackMax;

    @Schema(description = "同一计价节点内的优先级，数值大者优先")
    @TableField(value = "priority")
    private Integer priority;

    @Schema(description = "出资方 CostBearerEnum")
    @TableField(value = "cost_bearer")
    private CostBearerEnum costBearer;

    @Schema(description = "平台出资比例千分比")
    @TableField(value = "platform_share_permille")
    private Integer platformSharePermille;

    @Schema(description = "部分退款策略覆盖：NULL=跟随业务线 1=不补偿 2=发补偿券")
    @TableField(value = "partial_refund_policy")
    private PartialRefundPolicyEnum partialRefundPolicy;

    @Schema(description = "可用时段快照（按北京时间），NULL表示全天可用")
    @TableField(value = "usable_windows", typeHandler = JsonbTypeHandler.class)
    private String usableWindows;

    @Schema(description = "变更说明")
    @TableField(value = "change_note")
    private String changeNote;

    @Schema(description = "提交审核人")
    @TableField(value = "submitted_by")
    private Long submittedBy;

    @Schema(description = "提交审核时刻")
    @TableField(value = "submitted_at")
    private Instant submittedAt;

    @Schema(description = "审核人")
    @TableField(value = "reviewed_by")
    private Long reviewedBy;

    @Schema(description = "审核时刻")
    @TableField(value = "reviewed_at")
    private Instant reviewedAt;

    @Schema(description = "发布时刻")
    @TableField(value = "published_at")
    private Instant publishedAt;

    @Schema(description = "经济字段与范围规则的哈希值，发布时写入")
    @TableField(value = "content_hash")
    private String contentHash;

}
