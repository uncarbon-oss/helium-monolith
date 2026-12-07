package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.YesOrNoEnum;
import cc.uncarbon.module.coupon.enums.OwnerTypeEnum;
import cc.uncarbon.module.coupon.enums.TemplateStatusEnum;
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
 * 优惠券母版
 */
@TableName(value = "coupon_template")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class TemplateEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "母版编号")
    @TableField(value = "template_sn")
    private String templateSn;

    @Schema(description = "母版名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "母版描述")
    @TableField(value = "description")
    private String description;

    @Schema(description = "出券方 OwnerTypeEnum")
    @TableField(value = "owner_type")
    private OwnerTypeEnum ownerType;

    @Schema(description = "店铺编号（业务方的值），平台券为空串")
    @TableField(value = "owner_no")
    private String ownerNo;

    @Schema(description = "母版状态 TemplateStatusEnum")
    @TableField(value = "status")
    private TemplateStatusEnum status;

    @Schema(description = "当前已发布版本ID")
    @TableField(value = "current_version_id")
    private Long currentVersionId;

    @Schema(description = "系统母版标识（1=是，表示退款补偿母版，不可被普通计划引用）")
    @TableField(value = "system_template_flag")
    private YesOrNoEnum systemTemplateFlag;

    @Schema(description = "乐观锁版本号")
    @TableField(value = "revision")
    private Integer revision;

}
