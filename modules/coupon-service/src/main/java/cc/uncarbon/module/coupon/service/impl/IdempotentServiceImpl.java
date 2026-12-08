package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.IdempotentEntity;
import cc.uncarbon.module.coupon.dal.mapper.IdempotentMapper;
import cc.uncarbon.module.coupon.model.query.AdminIdempotentListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIdempotentUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IdempotentDTO;
import cc.uncarbon.module.coupon.service.IdempotentService;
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
 * 开放API幂等记录
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IdempotentServiceImpl implements IdempotentService {

    private static final String LOG_PREFIX = "[开放API幂等记录管理]";

    private final IdempotentMapper idempotentMapper;


    @Override
    public PageResult<IdempotentDTO> adminList(AdminIdempotentListQuery query) {
        Page<IdempotentEntity> entityPage = idempotentMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<IdempotentEntity>()
                        // 所属业务线ID
                        .eqIfPresent(IdempotentEntity::getBizLineId, query.getBizLineId())
                        // 接口编码，
                        .likeIfPresent(IdempotentEntity::getApiCode, query.getApiCode())
                        // 业务方请求号
                        .likeIfPresent(IdempotentEntity::getRequestNo, query.getRequestNo())
                        // 请求体SHA-256
                        .eqIfPresent(IdempotentEntity::getRequestSha256, query.getRequestSha256())
                        // 处理状态 IdempotentStatusEnum
                        .eqIfPresent(IdempotentEntity::getProcessStatus, query.getProcessStatus())
                        // 首次处理的响应快照
                        .eqIfPresent(IdempotentEntity::getResponseBody, query.getResponseBody())
                        // 过期时刻
                        .eqIfPresent(IdempotentEntity::getExpireAt, query.getExpireAt())
                        // 时间区间
                        .betweenIfPresent(IdempotentEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(IdempotentEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminIdempotentUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new IdempotentEntity();
        BeanUtil.copyProperties(request, entity);

        idempotentMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminIdempotentUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new IdempotentEntity();
        BeanUtil.copyProperties(request, entity);

        idempotentMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        idempotentMapper.deleteByIds(ids);
    }

    @Override
    public IdempotentDTO getById(Long id) {
        if (id == null) return null;
        var entity = idempotentMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public IdempotentDTO getNonnullById(Long id) throws NoRecordException {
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
    private IdempotentDTO convertEntity(IdempotentEntity entity) {
        if (entity == null) return null;

        var ret = new IdempotentDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<IdempotentDTO> convertList(List<IdempotentEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<IdempotentDTO> convertPage(Page<IdempotentEntity> entityPage) {
        return new PageResult<IdempotentDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = idempotentMapper.exists(
                new LambdaQueryWrapperX<IdempotentEntity>()
                        .select(IdempotentEntity::getId)
                        .eq(IdempotentEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminIdempotentUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = idempotentMapper.exists(new LambdaQueryWrapperX<IdempotentEntity>()
                // 并非原地更新
                .neIfPresent(IdempotentEntity::getId, request.getId())
                // 编码相同
                .eq(IdempotentEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
