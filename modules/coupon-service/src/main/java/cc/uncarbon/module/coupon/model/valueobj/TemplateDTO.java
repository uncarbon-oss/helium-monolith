package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.enums.OwnerTypeEnum;
import cc.uncarbon.module.coupon.enums.TemplateStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 优惠券母版
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TemplateDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "母版编号")
    private String templateSn;

    @Schema(description = "母版名称")
    private String name;

    @Schema(description = "母版描述")
    private String description;

    @Schema(description = "出券方 OwnerTypeEnum")
    private OwnerTypeEnum ownerType;

    @Schema(description = "店铺编号（业务方的值），平台券为空串")
    private String ownerNo;

    @Schema(description = "母版状态 TemplateStatusEnum")
    private TemplateStatusEnum status;

    @Schema(description = "当前已发布版本ID")
    private Long currentVersionId;

    @Schema(description = "系统母版标识（1=是，表示退款补偿母版，不可被普通计划引用）")
    private YesOrNoEnum systemTemplateFlag;

    @Schema(description = "乐观锁版本号")
    private Integer revision;

}
