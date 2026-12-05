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
 * 开放API幂等记录
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class IdempotentDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "接口编码，")
    private String apiCode;

    @Schema(description = "业务方请求号")
    private String requestNo;

    @Schema(description = "请求体SHA-256")
    private Bpchar requestHash;

    @Schema(description = "处理状态 IdempotentStatusEnum")
    private EnabledStatusEnum processStatus;

    @Schema(description = "首次处理的响应快照")
    private Jsonb responseBody;

    @Schema(description = "过期时刻")
    private Timestamptz expireAt;

}
