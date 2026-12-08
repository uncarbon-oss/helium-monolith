package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.enums.OwnerTypeEnum;
import cc.uncarbon.module.coupon.enums.TemplateStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 优惠券母版-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminTemplateUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "母版编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "母版编号最长{max}位")
    @NotBlank(message = "母版编号必填")
    private String templateSn;

    @Schema(description = "母版名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 100, message = "母版名称最长{max}位")
    @NotBlank(message = "母版名称必填")
    private String name;

    @Schema(description = "母版描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 500, message = "母版描述最长{max}位")
    @NotBlank(message = "母版描述必填")
    private String description;

    @Schema(description = "出券方 OwnerTypeEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出券方 OwnerTypeEnum必填")
    private OwnerTypeEnum ownerType;

    @Schema(description = "店铺编号（业务方的值），平台券为空串", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "店铺编号（业务方的值），平台券为空串最长{max}位")
    @NotBlank(message = "店铺编号（业务方的值），平台券为空串必填")
    private String ownerNo;

    @Schema(description = "母版状态 TemplateStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "母版状态 TemplateStatusEnum必填")
    private TemplateStatusEnum status;

    @Schema(description = "当前已发布版本ID")
    private Long currentVersionId;

    @Schema(description = "系统母版标识（1=是，表示退款补偿母版，不可被普通计划引用）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "系统母版标识（1=是，表示退款补偿母版，不可被普通计划引用）必填")
    private YesOrNoEnum systemTemplateFlag;

    @Schema(description = "乐观锁版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "乐观锁版本号必填")
    private Integer revision;

}
