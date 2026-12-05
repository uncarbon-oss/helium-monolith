package cc.uncarbon.module.coupon.model.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 叠加分组可同享关系（无记录即互斥）-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminStackGroupRelationUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "叠加分组ID（两者中较小者）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "叠加分组ID（两者中较小者）必填")
    private Long groupId;

    @Schema(description = "可同享的叠加分组ID（两者中较大者）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "可同享的叠加分组ID（两者中较大者）必填")
    private Long peerGroupId;

}
