package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.UsageEntity;
import cc.uncarbon.module.coupon.dal.mapper.UsageMapper;
import cc.uncarbon.module.coupon.model.query.AdminUsageListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageDTO;
import cc.uncarbon.module.coupon.service.UsageService;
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
 * 核销单（一个订单一行）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UsageServiceImpl implements UsageService {

    private static final String LOG_PREFIX = "[核销单（一个订单一行）管理]";

    private final UsageMapper usageMapper;


    @Override
    public PageResult<UsageDTO> adminList(AdminUsageListQuery query) {
        Page<UsageEntity> entityPage = usageMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<UsageEntity>()
                        // 所属业务线ID
                        .eqIfPresent(UsageEntity::getBizLineId, query.getBizLineId())
                        // 业务订单号
                        .likeIfPresent(UsageEntity::getOrderNo, query.getOrderNo())
                        // 用户编号
                        .likeIfPresent(UsageEntity::getUserNo, query.getUserNo())
                        // 核销单状态 UsageStatusEnum
                        .eqIfPresent(UsageEntity::getStatus, query.getStatus())
                        // 商品应付基数（分），已扣单品促销，不含运费
                        .eqIfPresent(UsageEntity::getGoodsAmount, query.getGoodsAmount())
                        // 运费（分），任何券不抵扣
                        .eqIfPresent(UsageEntity::getShippingAmount, query.getShippingAmount())
                        // 券优惠合计（分）
                        .eqIfPresent(UsageEntity::getDiscountAmount, query.getDiscountAmount())
                        // 用券后应付（分），含运费
                        .eqIfPresent(UsageEntity::getPayAmount, query.getPayAmount())
                        // 锁定超时时刻
                        .eqIfPresent(UsageEntity::getLockExpireAt, query.getLockExpireAt())
                        // 确认时刻
                        .eqIfPresent(UsageEntity::getConfirmedAt, query.getConfirmedAt())
                        // 计价引擎版本
                        .likeIfPresent(UsageEntity::getEngineVersion, query.getEngineVersion())
                        // 精简计价过程快照
                        .eqIfPresent(UsageEntity::getPricingTrace, query.getPricingTrace())
                        // 锁券入参快照（行项目与标签）
                        .eqIfPresent(UsageEntity::getRequestSnapshot, query.getRequestSnapshot())
                        // 时间区间
                        .betweenIfPresent(UsageEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(UsageEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminUsageUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new UsageEntity();
        BeanUtil.copyProperties(request, entity);

        usageMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminUsageUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new UsageEntity();
        BeanUtil.copyProperties(request, entity);

        usageMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        usageMapper.deleteByIds(ids);
    }

    @Override
    public UsageDTO getById(Long id) {
        if (id == null) return null;
        var entity = usageMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public UsageDTO getNonnullById(Long id) throws NoRecordException {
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
    private UsageDTO convertEntity(UsageEntity entity) {
        if (entity == null) return null;

        var ret = new UsageDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<UsageDTO> convertList(List<UsageEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<UsageDTO> convertPage(Page<UsageEntity> entityPage) {
        return new PageResult<UsageDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = usageMapper.exists(
                new LambdaQueryWrapperX<UsageEntity>()
                        .select(UsageEntity::getId)
                        .eq(UsageEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminUsageUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = usageMapper.exists(new LambdaQueryWrapperX<UsageEntity>()
                // 并非原地更新
                .neIfPresent(UsageEntity::getId, request.getId())
                // 编码相同
                .eq(UsageEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
