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
 * 事件发件箱
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class EventOutboxDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "事件类型，如 coupon.used、plan.exhausted")
    private String eventType;

    @Schema(description = "事件主体ID")
    private Long aggregateId;

    @Schema(description = "事件内容快照")
    private Jsonb payload;

    @Schema(description = "投递状态 OutboxStatusEnum")
    private EnabledStatusEnum status;

    @Schema(description = "已尝试次数")
    private Integer attemptCount;

    @Schema(description = "下次投递时刻")
    private Timestamptz nextAttemptAt;

    @Schema(description = "最近一次失败原因")
    private String lastError;

}
