package cc.uncarbon.module.coupon.model.valueobj;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 标签命名空间登记
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TagNamespaceDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "命名空间编码，如 cat、shop、brand、act、user_seg")
    private String code;

    @Schema(description = "说明")
    private String description;

}
