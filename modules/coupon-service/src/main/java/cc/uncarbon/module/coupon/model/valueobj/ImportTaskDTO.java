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
 * 批量导入发放任务
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ImportTaskDTO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "创建时刻")
    private Instant createdAt;

    @Schema(description = "更新时刻")
    private Instant updatedAt;

    @Schema(description = "投放计划ID")
    private Long planId;

    @Schema(description = "上传文件ID")
    private Long fileMetaId;

    @Schema(description = "文件SHA-256")
    private Bpchar fileSha256;

    @Schema(description = "任务状态 ImportTaskStatusEnum")
    private EnabledStatusEnum status;

    @Schema(description = "总行数")
    private Integer totalCount;

    @Schema(description = "成功行数")
    private Integer successCount;

    @Schema(description = "失败行数")
    private Integer failCount;

    @Schema(description = "失败明细文件ID")
    private Long errorFileMetaId;

}
