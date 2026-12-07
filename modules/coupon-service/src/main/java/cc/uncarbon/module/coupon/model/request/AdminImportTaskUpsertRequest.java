package cc.uncarbon.module.coupon.model.request;


import cc.uncarbon.module.coupon.enums.ImportTaskStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 批量导入发放任务-后台管理-新增/修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AdminImportTaskUpsertRequest implements Serializable {

    @Schema(description = "主键ID", title = "仅修改时使用")
    private Long id;

    @Schema(description = "投放计划ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "投放计划ID必填")
    private Long planId;

    @Schema(description = "上传文件ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "上传文件ID必填")
    private Long fileMetaId;

    @Schema(description = "文件SHA-256", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "文件SHA-256必填")
    private String fileSha256;

    @Schema(description = "任务状态 ImportTaskStatusEnum", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "任务状态 ImportTaskStatusEnum必填")
    private ImportTaskStatusEnum status;

    @Schema(description = "总行数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总行数必填")
    private Integer totalCount;

    @Schema(description = "成功行数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "成功行数必填")
    private Integer successCount;

    @Schema(description = "失败行数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "失败行数必填")
    private Integer failCount;

    @Schema(description = "失败明细文件ID")
    private Long errorFileMetaId;

}
