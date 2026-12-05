package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.UsageRefundLogEntity;
import cc.uncarbon.module.coupon.dal.mapper.UsageRefundLogMapper;
import cc.uncarbon.module.coupon.model.query.AdminUsageRefundLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageRefundLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageRefundLogDTO;
import cc.uncarbon.module.coupon.service.UsageRefundLogService;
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
 * 退款流水（一笔退款 × 一张券一行）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UsageRefundLogServiceImpl implements UsageRefundLogService {

    private static final String LOG_PREFIX = "[退款流水（一笔退款 × 一张券一行）管理]";

    private final UsageRefundLogMapper usageRefundLogMapper;


    @Override
    public PageResult<UsageRefundLogDTO> adminList(AdminUsageRefundLogListQuery query) {
        Page<UsageRefundLogEntity> entityPage = usageRefundLogMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<UsageRefundLogEntity>()
                        // 所属核销单ID
                        .eqIfPresent(UsageRefundLogEntity::getUsageId, query.getUsageId())
                        // 核销明细ID
                        .eqIfPresent(UsageRefundLogEntity::getUsageItemId, query.getUsageItemId())
                        // 业务退款单号
                        .likeIfPresent(UsageRefundLogEntity::getRefundNo, query.getRefundNo())
                        // 本次冲回的券额（分）
                        .eqIfPresent(UsageRefundLogEntity::getRefundAmount, query.getRefundAmount())
                        // 处理方式 RefundHandlingEnum
                        .eqIfPresent(UsageRefundLogEntity::getHandling, query.getHandling())
                        // 补偿券ID
                        .eqIfPresent(UsageRefundLogEntity::getCompensationInstanceId, query.getCompensationInstanceId())
                        // 按行明细快照
                        .eqIfPresent(UsageRefundLogEntity::getDetail, query.getDetail())
                        // 时间区间
                        .betweenIfPresent(UsageRefundLogEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(UsageRefundLogEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminUsageRefundLogUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new UsageRefundLogEntity();
        BeanUtil.copyProperties(request, entity);

        usageRefundLogMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminUsageRefundLogUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new UsageRefundLogEntity();
        BeanUtil.copyProperties(request, entity);

        usageRefundLogMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        usageRefundLogMapper.deleteByIds(ids);
    }

    @Override
    public UsageRefundLogDTO getById(Long id) {
        if (id == null) return null;
        var entity = usageRefundLogMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public UsageRefundLogDTO getNonnullById(Long id) throws NoRecordException {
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
    private UsageRefundLogDTO convertEntity(UsageRefundLogEntity entity) {
        if (entity == null) return null;

        var ret = new UsageRefundLogDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<UsageRefundLogDTO> convertList(List<UsageRefundLogEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<UsageRefundLogDTO> convertPage(Page<UsageRefundLogEntity> entityPage) {
        return new PageResult<UsageRefundLogDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = usageRefundLogMapper.exists(
                new LambdaQueryWrapperX<UsageRefundLogEntity>()
                        .select(UsageRefundLogEntity::getId)
                        .eq(UsageRefundLogEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminUsageRefundLogUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = usageRefundLogMapper.exists(new LambdaQueryWrapperX<UsageRefundLogEntity>()
                // 并非原地更新
                .neIfPresent(UsageRefundLogEntity::getId, request.getId())
                // 编码相同
                .eq(UsageRefundLogEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
