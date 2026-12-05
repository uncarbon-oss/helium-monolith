package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.ImportTaskEntity;
import cc.uncarbon.module.coupon.dal.mapper.ImportTaskMapper;
import cc.uncarbon.module.coupon.model.query.AdminImportTaskListQuery;
import cc.uncarbon.module.coupon.model.request.AdminImportTaskUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.ImportTaskDTO;
import cc.uncarbon.module.coupon.service.ImportTaskService;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * 批量导入发放任务
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ImportTaskServiceImpl implements ImportTaskService {

    private static final String LOG_PREFIX = "[批量导入发放任务管理]";

    private final ImportTaskMapper importTaskMapper;


    @Override
    public PageResult<ImportTaskDTO> adminList(AdminImportTaskListQuery query) {
        Page<ImportTaskEntity> entityPage = importTaskMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<ImportTaskEntity>()
                        // 投放计划ID
                        .eqIfPresent(ImportTaskEntity::getPlanId, query.getPlanId())
                        // 上传文件ID
                        .eqIfPresent(ImportTaskEntity::getFileMetaId, query.getFileMetaId())
                        // 文件SHA-256
                        .eqIfPresent(ImportTaskEntity::getFileSha256, query.getFileSha256())
                        // 任务状态 ImportTaskStatusEnum
                        .eqIfPresent(ImportTaskEntity::getStatus, query.getStatus())
                        // 总行数
                        .eqIfPresent(ImportTaskEntity::getTotalCount, query.getTotalCount())
                        // 成功行数
                        .eqIfPresent(ImportTaskEntity::getSuccessCount, query.getSuccessCount())
                        // 失败行数
                        .eqIfPresent(ImportTaskEntity::getFailCount, query.getFailCount())
                        // 失败明细文件ID
                        .eqIfPresent(ImportTaskEntity::getErrorFileMetaId, query.getErrorFileMetaId())
                        // 时间区间
                        .betweenIfPresent(ImportTaskEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(ImportTaskEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminImportTaskUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new ImportTaskEntity();
        BeanUtil.copyProperties(request, entity);

        importTaskMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminImportTaskUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new ImportTaskEntity();
        BeanUtil.copyProperties(request, entity);

        importTaskMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        importTaskMapper.deleteByIds(ids);
    }

    @Override
    public ImportTaskDTO getById(Long id) {
        if (id == null) return null;
        var entity = importTaskMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public ImportTaskDTO getNonnullById(Long id) throws NoRecordException {
        return NoRecordException.throwIfNull(getById(id));
    }


    /*
    ----------------------------------------------------------------
                        私有方法 private methods
    ----------------------------------------------------------------
     */

    /**
     * 实体转值对象
     */
    private ImportTaskDTO convertEntity(ImportTaskEntity entity) {
        if (entity == null) return null;

        var ret = new ImportTaskDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<ImportTaskDTO> convertList(List<ImportTaskEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<ImportTaskDTO> convertPage(Page<ImportTaskEntity> entityPage) {
        return new PageResult<ImportTaskDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = importTaskMapper.exists(
                new LambdaQueryWrapperX<ImportTaskEntity>()
                        .select(ImportTaskEntity::getId)
                        .eq(ImportTaskEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminImportTaskUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = importTaskMapper.exists(new LambdaQueryWrapperX<ImportTaskEntity>()
                // 并非原地更新
                .neIfPresent(ImportTaskEntity::getId, request.getId())
                // 编码相同
                .eq(ImportTaskEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
