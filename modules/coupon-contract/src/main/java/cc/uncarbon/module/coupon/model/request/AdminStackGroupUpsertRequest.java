package cc.uncarbon.module.coupon.model.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 叠加分组-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminStackGroupUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "分组编码，如 grp_shop", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 32, message = "分组编码，如 grp_shop最长{max}位")
    @NotBlank(message = "分组编码，如 grp_shop必填")
    private String code;

    @Schema(description = "分组名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 64, message = "分组名称最长{max}位")
    @NotBlank(message = "分组名称必填")
    private String name;

    @Schema(description = "组内每单最多使用张数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "组内每单最多使用张数必填")
    private Integer maxPerOrder;

}
