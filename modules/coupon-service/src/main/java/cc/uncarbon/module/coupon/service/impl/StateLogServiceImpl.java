package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.StateLogEntity;
import cc.uncarbon.module.coupon.dal.mapper.StateLogMapper;
import cc.uncarbon.module.coupon.model.query.AdminStateLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminStateLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.StateLogDTO;
import cc.uncarbon.module.coupon.service.StateLogService;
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
 * 状态变更流水（只记资金相关与异常流转）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class StateLogServiceImpl implements StateLogService {

    private static final String LOG_PREFIX = "[状态变更流水（只记资金相关与异常流转）管理]";

    private final StateLogMapper stateLogMapper;


    @Override
    public PageResult<StateLogDTO> adminList(AdminStateLogListQuery query) {
        Page<StateLogEntity> entityPage = stateLogMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<StateLogEntity>()
                        // 状态机编码，如 coupon_instance、issue_plan
                        .likeIfPresent(StateLogEntity::getMachineCode, query.getMachineCode())
                        // 实体ID
                        .eqIfPresent(StateLogEntity::getEntityId, query.getEntityId())
                        // 原状态值
                        .eqIfPresent(StateLogEntity::getFromStatus, query.getFromStatus())
                        // 新状态值
                        .eqIfPresent(StateLogEntity::getToStatus, query.getToStatus())
                        // 触发事件，如 CONFIRM、APPROVE
                        .likeIfPresent(StateLogEntity::getEventCode, query.getEventCode())
                        // 关联单号：order_no、refund_no或request_no
                        .likeIfPresent(StateLogEntity::getBizNo, query.getBizNo())
                        // 备注，如审核意见
                        .likeIfPresent(StateLogEntity::getRemark, query.getRemark())
                        // 时间区间
                        .betweenIfPresent(StateLogEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(StateLogEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminStateLogUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new StateLogEntity();
        BeanUtil.copyProperties(request, entity);

        stateLogMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminStateLogUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new StateLogEntity();
        BeanUtil.copyProperties(request, entity);

        stateLogMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        stateLogMapper.deleteByIds(ids);
    }

    @Override
    public StateLogDTO getById(Long id) {
        if (id == null) return null;
        var entity = stateLogMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public StateLogDTO getNonnullById(Long id) throws NoRecordException {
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
    private StateLogDTO convertEntity(StateLogEntity entity) {
        if (entity == null) return null;

        var ret = new StateLogDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<StateLogDTO> convertList(List<StateLogEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<StateLogDTO> convertPage(Page<StateLogEntity> entityPage) {
        return new PageResult<StateLogDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = stateLogMapper.exists(
                new LambdaQueryWrapperX<StateLogEntity>()
                        .select(StateLogEntity::getId)
                        .eq(StateLogEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminStateLogUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = stateLogMapper.exists(new LambdaQueryWrapperX<StateLogEntity>()
                // 并非原地更新
                .neIfPresent(StateLogEntity::getId, request.getId())
                // 编码相同
                .eq(StateLogEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
