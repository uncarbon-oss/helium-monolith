package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.UsageItemEntity;
import cc.uncarbon.module.coupon.dal.mapper.UsageItemMapper;
import cc.uncarbon.module.coupon.model.query.AdminUsageItemListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageItemUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageItemDTO;
import cc.uncarbon.module.coupon.service.UsageItemService;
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
 * 核销明细（一张券一行）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UsageItemServiceImpl implements UsageItemService {

    private static final String LOG_PREFIX = "[核销明细（一张券一行）管理]";

    private final UsageItemMapper usageItemMapper;


    @Override
    public PageResult<UsageItemDTO> adminList(AdminUsageItemListQuery query) {
        Page<UsageItemEntity> entityPage = usageItemMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<UsageItemEntity>()
                        // 所属核销单ID
                        .eqIfPresent(UsageItemEntity::getUsageId, query.getUsageId())
                        // 券实例ID
                        .eqIfPresent(UsageItemEntity::getInstanceId, query.getInstanceId())
                        // 计价节点快照
                        .eqIfPresent(UsageItemEntity::getPricingNodeSnapshot, query.getPricingNodeSnapshot())
                        // 该券在本单的优惠额（分）
                        .eqIfPresent(UsageItemEntity::getDiscountAmount, query.getDiscountAmount())
                        // 累计已冲回额（分）
                        .eqIfPresent(UsageItemEntity::getRefundedAmount, query.getRefundedAmount())
                        // 时间区间
                        .betweenIfPresent(UsageItemEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(UsageItemEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminUsageItemUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new UsageItemEntity();
        BeanUtil.copyProperties(request, entity);

        usageItemMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminUsageItemUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new UsageItemEntity();
        BeanUtil.copyProperties(request, entity);

        usageItemMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        usageItemMapper.deleteByIds(ids);
    }

    @Override
    public UsageItemDTO getById(Long id) {
        if (id == null) return null;
        var entity = usageItemMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public UsageItemDTO getNonnullById(Long id) throws NoRecordException {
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
    private UsageItemDTO convertEntity(UsageItemEntity entity) {
        if (entity == null) return null;

        var ret = new UsageItemDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<UsageItemDTO> convertList(List<UsageItemEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<UsageItemDTO> convertPage(Page<UsageItemEntity> entityPage) {
        return new PageResult<UsageItemDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = usageItemMapper.exists(
                new LambdaQueryWrapperX<UsageItemEntity>()
                        .select(UsageItemEntity::getId)
                        .eq(UsageItemEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminUsageItemUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = usageItemMapper.exists(new LambdaQueryWrapperX<UsageItemEntity>()
                // 并非原地更新
                .neIfPresent(UsageItemEntity::getId, request.getId())
                // 编码相同
                .eq(UsageItemEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
