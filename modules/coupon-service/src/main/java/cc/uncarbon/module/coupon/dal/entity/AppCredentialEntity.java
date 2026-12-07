package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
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
 * 开放API凭证
 */
@TableName(value = "coupon_app_credential")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class AppCredentialEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "AppKey，全局唯一，用于反查租户与业务线")
    @TableField(value = "app_key")
    private String appKey;

    @Schema(description = "AppSecret密文")
    @TableField(value = "app_secret_cipher")
    private String appSecretCipher;

    @Schema(description = "状态 EnabledStatusEnum：0=禁用 1=启用")
    @TableField(value = "status")
    private EnabledStatusEnum status;

    @Schema(description = "过期时刻，NULL表示长期有效")
    @TableField(value = "expire_at")
    private Instant expireAt;

}
