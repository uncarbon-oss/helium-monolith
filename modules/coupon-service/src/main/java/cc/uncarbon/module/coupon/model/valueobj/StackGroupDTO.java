package cc.uncarbon.module.coupon.model.valueobj;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 叠加分组
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class StackGroupDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "分组编码，如 grp_shop")
    private String code;

    @Schema(description = "分组名称")
    private String name;

    @Schema(description = "组内每单最多使用张数")
    private Integer maxPerOrder;

}
