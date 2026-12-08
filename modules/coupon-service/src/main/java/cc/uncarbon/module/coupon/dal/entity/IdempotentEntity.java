package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.module.coupon.dal.jsonb.JsonbTypeHandler;
import cc.uncarbon.module.coupon.enums.IdempotentStatusEnum;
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
 * 开放API幂等记录
 */
@TableName(value = "coupon_idempotent", autoResultMap = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class IdempotentEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "所属业务线ID")
    @TableField(value = "biz_line_id")
    private Long bizLineId;

    @Schema(description = "接口编码，")
    @TableField(value = "api_code")
    private String apiCode;

    @Schema(description = "业务方请求号")
    @TableField(value = "request_no")
    private String requestNo;

    @Schema(description = "请求体SHA-256")
    @TableField(value = "request_sha256")
    private String requestSha256;

    @Schema(description = "处理状态 IdempotentStatusEnum")
    @TableField(value = "process_status")
    private IdempotentStatusEnum processStatus;

    @Schema(description = "首次处理的响应快照")
    @TableField(value = "response_body", typeHandler = JsonbTypeHandler.class)
    private String responseBody;

    @Schema(description = "过期时刻")
    @TableField(value = "expire_at")
    private Instant expireAt;

}
