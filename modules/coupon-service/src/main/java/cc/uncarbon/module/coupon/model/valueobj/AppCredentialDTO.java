package cc.uncarbon.module.coupon.model.valueobj;


import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 开放API凭证
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AppCredentialDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "AppKey，全局唯一，用于反查租户与业务线")
    private String appKey;

    @Schema(description = "AppSecret密文")
    private String appSecretCipher;

    @Schema(description = "状态 EnabledStatusEnum：0=禁用 1=启用")
    private EnabledStatusEnum status;

    @Schema(description = "过期时刻，NULL表示长期有效")
    private Timestamptz expireAt;

}
