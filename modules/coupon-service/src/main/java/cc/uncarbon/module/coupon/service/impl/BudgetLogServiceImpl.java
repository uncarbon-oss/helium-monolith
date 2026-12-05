package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.BudgetLogEntity;
import cc.uncarbon.module.coupon.dal.mapper.BudgetLogMapper;
import cc.uncarbon.module.coupon.model.query.AdminBudgetLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBudgetLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BudgetLogDTO;
import cc.uncarbon.module.coupon.service.BudgetLogService;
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
 * 预算流水（只追加）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BudgetLogServiceImpl implements BudgetLogService {

    private static final String LOG_PREFIX = "[预算流水（只追加）管理]";

    private final BudgetLogMapper budgetLogMapper;


    @Override
    public PageResult<BudgetLogDTO> adminList(AdminBudgetLogListQuery query) {
        Page<BudgetLogEntity> entityPage = budgetLogMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<BudgetLogEntity>()
                        // 预算池ID
                        .eqIfPresent(BudgetLogEntity::getPoolId, query.getPoolId())
                        // 流水类型 BudgetLogTypeEnum
                        .eqIfPresent(BudgetLogEntity::getLogType, query.getLogType())
                        // 来源类型 BudgetSourceTypeEnum
                        .eqIfPresent(BudgetLogEntity::getSourceType, query.getSourceType())
                        // 来源记录ID；人工操作为0
                        .eqIfPresent(BudgetLogEntity::getSourceId, query.getSourceId())
                        // 总额变化（分）
                        .eqIfPresent(BudgetLogEntity::getTotalDelta, query.getTotalDelta())
                        // 占用额变化（分）
                        .eqIfPresent(BudgetLogEntity::getReservedDelta, query.getReservedDelta())
                        // 实耗额变化（分）
                        .eqIfPresent(BudgetLogEntity::getConsumedDelta, query.getConsumedDelta())
                        // 备注
                        .likeIfPresent(BudgetLogEntity::getRemark, query.getRemark())
                        // 时间区间
                        .betweenIfPresent(BudgetLogEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(BudgetLogEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminBudgetLogUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new BudgetLogEntity();
        BeanUtil.copyProperties(request, entity);

        budgetLogMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminBudgetLogUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new BudgetLogEntity();
        BeanUtil.copyProperties(request, entity);

        budgetLogMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        budgetLogMapper.deleteByIds(ids);
    }

    @Override
    public BudgetLogDTO getById(Long id) {
        if (id == null) return null;
        var entity = budgetLogMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public BudgetLogDTO getNonnullById(Long id) throws NoRecordException {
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
    private BudgetLogDTO convertEntity(BudgetLogEntity entity) {
        if (entity == null) return null;

        var ret = new BudgetLogDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<BudgetLogDTO> convertList(List<BudgetLogEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<BudgetLogDTO> convertPage(Page<BudgetLogEntity> entityPage) {
        return new PageResult<BudgetLogDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = budgetLogMapper.exists(
                new LambdaQueryWrapperX<BudgetLogEntity>()
                        .select(BudgetLogEntity::getId)
                        .eq(BudgetLogEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminBudgetLogUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = budgetLogMapper.exists(new LambdaQueryWrapperX<BudgetLogEntity>()
                // 并非原地更新
                .neIfPresent(BudgetLogEntity::getId, request.getId())
                // 编码相同
                .eq(BudgetLogEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
