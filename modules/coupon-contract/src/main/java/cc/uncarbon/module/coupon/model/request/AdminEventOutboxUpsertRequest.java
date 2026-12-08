package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.OutboxStatusEnum;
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
 * 事件发件箱-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminEventOutboxUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "事件类型，如 coupon.used、plan.exhausted", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "事件类型，如 coupon.used、plan.exhausted最长{max}位")
    @NotBlank(message = "事件类型，如 coupon.used、plan.exhausted必填")
    private String eventType;

    @Schema(description = "事件主体ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件主体ID必填")
    private Long aggregateId;

    @Schema(description = "事件内容快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件内容快照必填")
    private String payload;

    @Schema(description = "投递状态 OutboxStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "投递状态 OutboxStatusEnum必填")
    private OutboxStatusEnum status;

    @Schema(description = "已尝试次数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "已尝试次数必填")
    private Integer attemptCount;

    @Schema(description = "下次投递时刻", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "下次投递时刻必填")
    private Instant nextAttemptAt;

    @Schema(description = "最近一次失败原因", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 500, message = "最近一次失败原因最长{max}位")
    @NotBlank(message = "最近一次失败原因必填")
    private String lastError;

}
