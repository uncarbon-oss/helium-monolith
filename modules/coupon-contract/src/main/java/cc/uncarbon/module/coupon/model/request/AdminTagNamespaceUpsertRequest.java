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
 * 标签命名空间登记-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminTagNamespaceUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "所属业务线ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属业务线ID必填")
    private Long bizLineId;

    @Schema(description = "命名空间编码，如 cat、shop、brand、act、user_seg", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 16, message = "命名空间编码，如 cat、shop、brand、act、user_seg最长{max}位")
    @NotBlank(message = "命名空间编码，如 cat、shop、brand、act、user_seg必填")
    private String code;

    @Schema(description = "说明", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(max = 200, message = "说明最长{max}位")
    @NotBlank(message = "说明必填")
    private String description;

}
