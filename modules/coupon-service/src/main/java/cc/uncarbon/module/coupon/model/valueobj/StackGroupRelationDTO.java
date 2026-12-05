package cc.uncarbon.module.coupon.model.valueobj;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 叠加分组可同享关系（无记录即互斥）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class StackGroupRelationDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "叠加分组ID（两者中较小者）")
    private Long groupId;

    @Schema(description = "可同享的叠加分组ID（两者中较大者）")
    private Long peerGroupId;

}
