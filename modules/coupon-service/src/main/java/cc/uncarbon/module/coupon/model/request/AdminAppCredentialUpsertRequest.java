package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 开放API凭证-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminAppCredentialUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "AppKey，全局唯一，用于反查租户与业务线", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "AppKey，全局唯一，用于反查租户与业务线最长{max}位")
    @NotBlank(message = "AppKey，全局唯一，用于反查租户与业务线必填")
    private String appKey;

    @Schema(description = "AppSecret密文", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 512, message = "AppSecret密文最长{max}位")
    @NotBlank(message = "AppSecret密文必填")
    private String appSecretCipher;

    @Schema(description = "状态 EnabledStatusEnum：0=禁用 1=启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "状态 EnabledStatusEnum：0=禁用 1=启用必填")
    private EnabledStatusEnum status;

    @Schema(description = "过期时刻，NULL表示长期有效")
    private Instant expireAt;

}
