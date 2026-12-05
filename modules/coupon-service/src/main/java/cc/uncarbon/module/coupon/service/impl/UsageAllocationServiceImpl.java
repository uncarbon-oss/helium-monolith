package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.UsageAllocationEntity;
import cc.uncarbon.module.coupon.dal.mapper.UsageAllocationMapper;
import cc.uncarbon.module.coupon.model.query.AdminUsageAllocationListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageAllocationUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageAllocationDTO;
import cc.uncarbon.module.coupon.service.UsageAllocationService;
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
 * 分摊明细（一张券在一个订单行上一行）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UsageAllocationServiceImpl implements UsageAllocationService {

    private static final String LOG_PREFIX = "[分摊明细（一张券在一个订单行上一行）管理]";

    private final UsageAllocationMapper usageAllocationMapper;


    @Override
    public PageResult<UsageAllocationDTO> adminList(AdminUsageAllocationListQuery query) {
        Page<UsageAllocationEntity> entityPage = usageAllocationMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<UsageAllocationEntity>()
                        // 所属核销明细ID
                        .eqIfPresent(UsageAllocationEntity::getUsageItemId, query.getUsageItemId())
                        // 业务订单行号
                        .likeIfPresent(UsageAllocationEntity::getLineNo, query.getLineNo())
                        // 商品编号
                        .likeIfPresent(UsageAllocationEntity::getSkuNo, query.getSkuNo())
                        // 行数量
                        .eqIfPresent(UsageAllocationEntity::getQuantity, query.getQuantity())
                        // 分摊到本行的优惠额（分）
                        .eqIfPresent(UsageAllocationEntity::getAllocatedAmount, query.getAllocatedAmount())
                        // 累计已退数量
                        .eqIfPresent(UsageAllocationEntity::getRefundedQuantity, query.getRefundedQuantity())
                        // 累计已冲回额（分）
                        .eqIfPresent(UsageAllocationEntity::getRefundedAmount, query.getRefundedAmount())
                        // 时间区间
                        .betweenIfPresent(UsageAllocationEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(UsageAllocationEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminUsageAllocationUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new UsageAllocationEntity();
        BeanUtil.copyProperties(request, entity);

        usageAllocationMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminUsageAllocationUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new UsageAllocationEntity();
        BeanUtil.copyProperties(request, entity);

        usageAllocationMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        usageAllocationMapper.deleteByIds(ids);
    }

    @Override
    public UsageAllocationDTO getById(Long id) {
        if (id == null) return null;
        var entity = usageAllocationMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public UsageAllocationDTO getNonnullById(Long id) throws NoRecordException {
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
    private UsageAllocationDTO convertEntity(UsageAllocationEntity entity) {
        if (entity == null) return null;

        var ret = new UsageAllocationDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<UsageAllocationDTO> convertList(List<UsageAllocationEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<UsageAllocationDTO> convertPage(Page<UsageAllocationEntity> entityPage) {
        return new PageResult<UsageAllocationDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = usageAllocationMapper.exists(
                new LambdaQueryWrapperX<UsageAllocationEntity>()
                        .select(UsageAllocationEntity::getId)
                        .eq(UsageAllocationEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminUsageAllocationUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = usageAllocationMapper.exists(new LambdaQueryWrapperX<UsageAllocationEntity>()
                // 并非原地更新
                .neIfPresent(UsageAllocationEntity::getId, request.getId())
                // 编码相同
                .eq(UsageAllocationEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
