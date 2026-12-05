package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.BudgetPoolEntity;
import cc.uncarbon.module.coupon.dal.mapper.BudgetPoolMapper;
import cc.uncarbon.module.coupon.model.query.AdminBudgetPoolListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBudgetPoolUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BudgetPoolDTO;
import cc.uncarbon.module.coupon.service.BudgetPoolService;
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
 * 预算池
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BudgetPoolServiceImpl implements BudgetPoolService {

    private static final String LOG_PREFIX = "[预算池管理]";

    private final BudgetPoolMapper budgetPoolMapper;


    @Override
    public PageResult<BudgetPoolDTO> adminList(AdminBudgetPoolListQuery query) {
        Page<BudgetPoolEntity> entityPage = budgetPoolMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<BudgetPoolEntity>()
                        // 所属业务线ID
                        .eqIfPresent(BudgetPoolEntity::getBizLineId, query.getBizLineId())
                        // 预算池名称
                        .likeIfPresent(BudgetPoolEntity::getName, query.getName())
                        // 出资方 CostBearerEnum
                        .eqIfPresent(BudgetPoolEntity::getCostBearer, query.getCostBearer())
                        // 预算总额（分）
                        .eqIfPresent(BudgetPoolEntity::getTotalAmount, query.getTotalAmount())
                        // 已占用额（分），发券时占用
                        .eqIfPresent(BudgetPoolEntity::getReservedAmount, query.getReservedAmount())
                        // 已实耗额（分），核销确认时转入
                        .eqIfPresent(BudgetPoolEntity::getConsumedAmount, query.getConsumedAmount())
                        // 告警水位千分比
                        .eqIfPresent(BudgetPoolEntity::getAlertPermille, query.getAlertPermille())
                        // 时间区间
                        .betweenIfPresent(BudgetPoolEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(BudgetPoolEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminBudgetPoolUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new BudgetPoolEntity();
        BeanUtil.copyProperties(request, entity);

        budgetPoolMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminBudgetPoolUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new BudgetPoolEntity();
        BeanUtil.copyProperties(request, entity);

        budgetPoolMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        budgetPoolMapper.deleteByIds(ids);
    }

    @Override
    public BudgetPoolDTO getById(Long id) {
        if (id == null) return null;
        var entity = budgetPoolMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public BudgetPoolDTO getNonnullById(Long id) throws NoRecordException {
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
    private BudgetPoolDTO convertEntity(BudgetPoolEntity entity) {
        if (entity == null) return null;

        var ret = new BudgetPoolDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<BudgetPoolDTO> convertList(List<BudgetPoolEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<BudgetPoolDTO> convertPage(Page<BudgetPoolEntity> entityPage) {
        return new PageResult<BudgetPoolDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = budgetPoolMapper.exists(
                new LambdaQueryWrapperX<BudgetPoolEntity>()
                        .select(BudgetPoolEntity::getId)
                        .eq(BudgetPoolEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminBudgetPoolUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = budgetPoolMapper.exists(new LambdaQueryWrapperX<BudgetPoolEntity>()
                // 并非原地更新
                .neIfPresent(BudgetPoolEntity::getId, request.getId())
                // 编码相同
                .eq(BudgetPoolEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
