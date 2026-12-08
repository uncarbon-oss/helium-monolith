package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.IdempotentStatusEnum;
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
 * 开放API幂等记录-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminIdempotentUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "接口编码，", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "接口编码，最长{max}位")
    @NotBlank(message = "接口编码，必填")
    private String apiCode;

    @Schema(description = "业务方请求号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "业务方请求号最长{max}位")
    @NotBlank(message = "业务方请求号必填")
    private String requestNo;

    @Schema(description = "请求体SHA-256", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "请求体SHA-256必填")
    private String requestSha256;

    @Schema(description = "处理状态 IdempotentStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "处理状态 IdempotentStatusEnum必填")
    private IdempotentStatusEnum processStatus;

    @Schema(description = "首次处理的响应快照")
    private String responseBody;

    @Schema(description = "过期时刻", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "过期时刻必填")
    private Instant expireAt;

}
