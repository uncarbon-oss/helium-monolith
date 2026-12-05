package cc.uncarbon.module.coupon.model.query;


import cc.uncarbon.framework.helium.base.page.PageParam;
import cc.uncarbon.framework.helium.base.page.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

/**
 * 标签命名空间登记-后台管理-分页查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminTagNamespaceListQuery implements Serializable, PageQuery {

    @Schema(description = "分页查询参数")
    private PageParam pageParam;

    @Schema(description = "时间区间起")
    private Instant beginAt;

    @Schema(description = "时间区间止")
    private Instant endAt;

    @Schema(description = "所属业务线ID")
    private Long bizLineId;

    @Schema(description = "命名空间编码，如 cat、shop、brand、act、user_seg")
    private String code;

    @Schema(description = "说明")
    private String description;

}
