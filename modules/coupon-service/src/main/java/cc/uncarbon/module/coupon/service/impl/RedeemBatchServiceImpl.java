package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.RedeemBatchEntity;
import cc.uncarbon.module.coupon.dal.mapper.RedeemBatchMapper;
import cc.uncarbon.module.coupon.model.query.AdminRedeemBatchListQuery;
import cc.uncarbon.module.coupon.model.request.AdminRedeemBatchUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.RedeemBatchDTO;
import cc.uncarbon.module.coupon.service.RedeemBatchService;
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
 * 兑换码批次
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class RedeemBatchServiceImpl implements RedeemBatchService {

    private static final String LOG_PREFIX = "[兑换码批次管理]";

    private final RedeemBatchMapper redeemBatchMapper;


    @Override
    public PageResult<RedeemBatchDTO> adminList(AdminRedeemBatchListQuery query) {
        Page<RedeemBatchEntity> entityPage = redeemBatchMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<RedeemBatchEntity>()
                        // 投放计划ID
                        .eqIfPresent(RedeemBatchEntity::getPlanId, query.getPlanId())
                        // 批次编号
                        .likeIfPresent(RedeemBatchEntity::getBatchSn, query.getBatchSn())
                        // 码类型 RedeemCodeKindEnum
                        .eqIfPresent(RedeemBatchEntity::getCodeKind, query.getCodeKind())
                        // 通用口令明文，一码一用时为NULL
                        .likeIfPresent(RedeemBatchEntity::getSharedCode, query.getSharedCode())
                        // 码数量；通用口令为可兑换总次数
                        .eqIfPresent(RedeemBatchEntity::getQuantity, query.getQuantity())
                        // 每人在本批次最多成功兑换次数
                        .eqIfPresent(RedeemBatchEntity::getPerUserSuccessLimit, query.getPerUserSuccessLimit())
                        // 状态 EnabledStatusEnum
                        .eqIfPresent(RedeemBatchEntity::getStatus, query.getStatus())
                        // 时间区间
                        .betweenIfPresent(RedeemBatchEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(RedeemBatchEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminRedeemBatchUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new RedeemBatchEntity();
        BeanUtil.copyProperties(request, entity);

        redeemBatchMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminRedeemBatchUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new RedeemBatchEntity();
        BeanUtil.copyProperties(request, entity);

        redeemBatchMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        redeemBatchMapper.deleteByIds(ids);
    }

    @Override
    public RedeemBatchDTO getById(Long id) {
        if (id == null) return null;
        var entity = redeemBatchMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public RedeemBatchDTO getNonnullById(Long id) throws NoRecordException {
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
    private RedeemBatchDTO convertEntity(RedeemBatchEntity entity) {
        if (entity == null) return null;

        var ret = new RedeemBatchDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<RedeemBatchDTO> convertList(List<RedeemBatchEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<RedeemBatchDTO> convertPage(Page<RedeemBatchEntity> entityPage) {
        return new PageResult<RedeemBatchDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = redeemBatchMapper.exists(
                new LambdaQueryWrapperX<RedeemBatchEntity>()
                        .select(RedeemBatchEntity::getId)
                        .eq(RedeemBatchEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminRedeemBatchUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = redeemBatchMapper.exists(new LambdaQueryWrapperX<RedeemBatchEntity>()
                // 并非原地更新
                .neIfPresent(RedeemBatchEntity::getId, request.getId())
                // 编码相同
                .eq(RedeemBatchEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
