package cc.uncarbon.module.coupon.dal.entity;


import cc.uncarbon.framework.helium.db.entity.AbstractTenantGenericEntity;
import cc.uncarbon.framework.helium.db.enums.EnabledStatusEnum;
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

/**
 * 批量导入发放任务
 */
@TableName(value = "coupon_import_task")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class ImportTaskEntity extends AbstractTenantGenericEntity {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主键ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "投放计划ID")
    @TableField(value = "plan_id")
    private Long planId;

    @Schema(description = "上传文件ID")
    @TableField(value = "file_meta_id")
    private Long fileMetaId;

    @Schema(description = "文件SHA-256")
    @TableField(value = "file_sha256")
    private Bpchar fileSha256;

    @Schema(description = "任务状态 ImportTaskStatusEnum")
    @TableField(value = "status")
    private EnabledStatusEnum status;

    @Schema(description = "总行数")
    @TableField(value = "total_count")
    private Integer totalCount;

    @Schema(description = "成功行数")
    @TableField(value = "success_count")
    private Integer successCount;

    @Schema(description = "失败行数")
    @TableField(value = "fail_count")
    private Integer failCount;

    @Schema(description = "失败明细文件ID")
    @TableField(value = "error_file_meta_id")
    private Long errorFileMetaId;

}
