package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 优惠券母版版本（发布后只读）-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminTemplateVersionListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "所属母版ID")
    private Long templateId;

    @Schema(description = "版本序号，母版内从1递增")
    private Integer versionIndex;

    @Schema(description = "版本状态 TemplateVersionStatusEnum")
    private EnabledStatusEnum status;

    @Schema(description = "优惠类型 CouponTypeEnum")
    private Integer couponType;

    @Schema(description = "优惠类型 CouponTypeEnum")
    private Integer couponType;

    @Schema(description = "使用门槛（分）")
    private Long thresholdAmount;

    @Schema(description = "满减额（分），满减券必填")
    private Long discountAmount;

    @Schema(description = "折扣率千分比，800表示8折，折扣券必填")
    private Integer discountRatePermille;

    @Schema(description = "折扣封顶（分），折扣券必填")
    private Long maxDiscountAmount;

    @Schema(description = "用券后最低实付（分）")
    private Long minPayAmount;

    @Schema(description = "允许0元单：0=否 1=是（需白名单权限）")
    private YesOrNoEnum allowZeroPayFlag;

    @Schema(description = "发放时指定面额：0=否 1=是（仅系统补偿母版）")
    private YesOrNoEnum dynamicFaceValueFlag;

    @Schema(description = "有效期模式 ValidityModeEnum")
    private Integer validityMode;

    @Schema(description = "固定日期开始时刻")
    private Timestamptz validStartAt;

    @Schema(description = "固定日期结束时刻；两者取早模式下为封顶时刻")
    private Timestamptz validEndAt;

    @Schema(description = "领取后N的N")
    private Integer relativeValue;

    @Schema(description = "领取后N的单位 ValidityUnitEnum")
    private Integer relativeUnit;

    @Schema(description = "日语义 DayBoundaryEnum")
    private Integer dayBoundary;

    @Schema(description = "领取后延迟生效秒数")
    private Integer effectiveDelaySeconds;

    @Schema(description = "计价节点 PricingNodeEnum")
    private Integer pricingNode;

    @Schema(description = "叠加分组ID")
    private Long stackGroupId;

    @Schema(description = "同母版每单最多使用张数")
    private Integer selfStackMax;

    @Schema(description = "同一计价节点内的优先级，数值大者优先")
    private Integer priority;

    @Schema(description = "出资方 CostBearerEnum")
    private Integer costBearer;

    @Schema(description = "平台出资比例千分比")
    private Integer platformSharePermille;

    @Schema(description = "部分退款策略覆盖：NULL=跟随业务线 1=不补偿 2=发补偿券")
    private Integer partialRefundPolicy;

    @Schema(description = "可用时段快照（按北京时间），NULL表示全天可用")
    private Jsonb usableWindows;

    @Schema(description = "变更说明")
    private String changeNote;

    @Schema(description = "提交审核人")
    private Long submittedBy;

    @Schema(description = "提交审核时刻")
    private Timestamptz submittedAt;

    @Schema(description = "审核人")
    private Long reviewedBy;

    @Schema(description = "审核时刻")
    private Timestamptz reviewedAt;

    @Schema(description = "发布时刻")
    private Timestamptz publishedAt;

    @Schema(description = "经济字段与范围规则的哈希值，发布时写入")
    private Bpchar contentHash;

}
