package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.OutboxStatusEnum;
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
 * 事件发件箱
 */
@TableName(value = "coupon_outbox", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class EventOutboxEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "事件类型，如 coupon.used、plan.exhausted")
    @TableField(value = "event_type")
    private String eventType;

    @Schema(description = "事件主体ID")
    @TableField(value = "aggregate_id")
    private Long aggregateId;

    @Schema(description = "事件内容快照")
    @TableField(value = "payload", typeHandler = JsonbTypeHandler.class)
    private String payload;

    @Schema(description = "投递状态 OutboxStatusEnum")
    @TableField(value = "status")
    private OutboxStatusEnum status;

    @Schema(description = "已尝试次数")
    @TableField(value = "attempt_count")
    private Integer attemptCount;

    @Schema(description = "下次投递时刻")
    @TableField(value = "next_attempt_at")
    private Instant nextAttemptAt;

    @Schema(description = "最近一次失败原因")
    @TableField(value = "last_error")
    private String lastError;

}
