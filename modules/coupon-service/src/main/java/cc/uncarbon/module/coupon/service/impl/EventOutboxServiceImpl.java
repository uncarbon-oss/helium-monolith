package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.EventOutboxEntity;
import cc.uncarbon.module.coupon.dal.mapper.EventOutboxMapper;
import cc.uncarbon.module.coupon.model.query.AdminEventOutboxListQuery;
import cc.uncarbon.module.coupon.model.request.AdminEventOutboxUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.EventOutboxDTO;
import cc.uncarbon.module.coupon.service.EventOutboxService;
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
 * 事件发件箱
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EventOutboxServiceImpl implements EventOutboxService {

    private static final String LOG_PREFIX = "[事件发件箱管理]";

    private final EventOutboxMapper eventOutboxMapper;


    @Override
    public PageResult<EventOutboxDTO> adminList(AdminEventOutboxListQuery query) {
        Page<EventOutboxEntity> entityPage = eventOutboxMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<EventOutboxEntity>()
                        // 所属业务线ID
                        .eqIfPresent(EventOutboxEntity::getBizLineId, query.getBizLineId())
                        // 事件类型，如 coupon.used、plan.exhausted
                        .likeIfPresent(EventOutboxEntity::getEventType, query.getEventType())
                        // 事件主体ID
                        .eqIfPresent(EventOutboxEntity::getAggregateId, query.getAggregateId())
                        // 事件内容快照
                        .eqIfPresent(EventOutboxEntity::getPayload, query.getPayload())
                        // 投递状态 OutboxStatusEnum
                        .eqIfPresent(EventOutboxEntity::getStatus, query.getStatus())
                        // 已尝试次数
                        .eqIfPresent(EventOutboxEntity::getAttemptCount, query.getAttemptCount())
                        // 下次投递时刻
                        .eqIfPresent(EventOutboxEntity::getNextAttemptAt, query.getNextAttemptAt())
                        // 最近一次失败原因
                        .likeIfPresent(EventOutboxEntity::getLastError, query.getLastError())
                        // 时间区间
                        .betweenIfPresent(EventOutboxEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(EventOutboxEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminEventOutboxUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new EventOutboxEntity();
        BeanUtil.copyProperties(request, entity);

        eventOutboxMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminEventOutboxUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new EventOutboxEntity();
        BeanUtil.copyProperties(request, entity);

        eventOutboxMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        eventOutboxMapper.deleteByIds(ids);
    }

    @Override
    public EventOutboxDTO getById(Long id) {
        if (id == null) return null;
        var entity = eventOutboxMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public EventOutboxDTO getNonnullById(Long id) throws NoRecordException {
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
    private EventOutboxDTO convertEntity(EventOutboxEntity entity) {
        if (entity == null) return null;

        var ret = new EventOutboxDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<EventOutboxDTO> convertList(List<EventOutboxEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<EventOutboxDTO> convertPage(Page<EventOutboxEntity> entityPage) {
        return new PageResult<EventOutboxDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = eventOutboxMapper.exists(
                new LambdaQueryWrapperX<EventOutboxEntity>()
                        .select(EventOutboxEntity::getId)
                        .eq(EventOutboxEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminEventOutboxUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = eventOutboxMapper.exists(new LambdaQueryWrapperX<EventOutboxEntity>()
                // 并非原地更新
                .neIfPresent(EventOutboxEntity::getId, request.getId())
                // 编码相同
                .eq(EventOutboxEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
