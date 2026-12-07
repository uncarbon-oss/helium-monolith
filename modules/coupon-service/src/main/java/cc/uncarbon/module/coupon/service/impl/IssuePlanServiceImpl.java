package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.IssuePlanEntity;
import cc.uncarbon.module.coupon.dal.mapper.IssuePlanMapper;
import cc.uncarbon.module.coupon.model.query.AdminIssuePlanListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIssuePlanUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IssuePlanDTO;
import cc.uncarbon.module.coupon.service.IssuePlanService;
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
 * 投放计划
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IssuePlanServiceImpl implements IssuePlanService {

    private static final String LOG_PREFIX = "[投放计划管理]";

    private final IssuePlanMapper issuePlanMapper;


    @Override
    public PageResult<IssuePlanDTO> adminList(AdminIssuePlanListQuery query) {
        Page<IssuePlanEntity> entityPage = issuePlanMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<IssuePlanEntity>()
                        // 所属业务线ID
                        .eqIfPresent(IssuePlanEntity::getBizLineId, query.getBizLineId())
                        // 计划编号
                        .likeIfPresent(IssuePlanEntity::getPlanSn, query.getPlanSn())
                        // 计划名称
                        .likeIfPresent(IssuePlanEntity::getName, query.getName())
                        // 母版ID
                        .eqIfPresent(IssuePlanEntity::getTemplateId, query.getTemplateId())
                        // 锁定的母版版本ID
                        .eqIfPresent(IssuePlanEntity::getTemplateVersionId, query.getTemplateVersionId())
                        // 发放渠道 IssueChannelEnum
                        .eqIfPresent(IssuePlanEntity::getIssueChannel, query.getIssueChannel())
                        // 计划状态 IssuePlanStatusEnum
                        .eqIfPresent(IssuePlanEntity::getStatus, query.getStatus())
                        // 发放开始时刻（含）
                        .eqIfPresent(IssuePlanEntity::getStartAt, query.getStartAt())
                        // 发放结束时刻（不含）
                        .eqIfPresent(IssuePlanEntity::getEndAt, query.getPlanEndAt())
                        // 计划总量
                        .eqIfPresent(IssuePlanEntity::getTotalQuantity, query.getTotalQuantity())
                        // 已发放数量
                        .eqIfPresent(IssuePlanEntity::getIssuedQuantity, query.getIssuedQuantity())
                        // 每人总限领，0=不限
                        .eqIfPresent(IssuePlanEntity::getPerUserTotalLimit, query.getPerUserTotalLimit())
                        // 周期限领周期 ReceivePeriodEnum
                        .eqIfPresent(IssuePlanEntity::getReceivePeriod, query.getReceivePeriod())
                        // 每人每周期限领，0=不限
                        .eqIfPresent(IssuePlanEntity::getPerUserPeriodLimit, query.getPerUserPeriodLimit())
                        // 同一用户两次领取的最小间隔秒数
                        .eqIfPresent(IssuePlanEntity::getCooldownSeconds, query.getCooldownSeconds())
                        // 预算池ID
                        .eqIfPresent(IssuePlanEntity::getBudgetPoolId, query.getBudgetPoolId())
                        // 提交审核人
                        .eqIfPresent(IssuePlanEntity::getSubmittedBy, query.getSubmittedBy())
                        // 提交审核时刻
                        .eqIfPresent(IssuePlanEntity::getSubmittedAt, query.getSubmittedAt())
                        // 审核人
                        .eqIfPresent(IssuePlanEntity::getReviewedBy, query.getReviewedBy())
                        // 审核时刻
                        .eqIfPresent(IssuePlanEntity::getReviewedAt, query.getReviewedAt())
                        // 乐观锁版本号
                        .eqIfPresent(IssuePlanEntity::getRevision, query.getRevision())
                        // 时间区间
                        .betweenIfPresent(IssuePlanEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(IssuePlanEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminIssuePlanUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new IssuePlanEntity();
        BeanUtil.copyProperties(request, entity);

        issuePlanMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminIssuePlanUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new IssuePlanEntity();
        BeanUtil.copyProperties(request, entity);

        issuePlanMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        issuePlanMapper.deleteByIds(ids);
    }

    @Override
    public IssuePlanDTO getById(Long id) {
        if (id == null) return null;
        var entity = issuePlanMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public IssuePlanDTO getNonnullById(Long id) throws NoRecordException {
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
    private IssuePlanDTO convertEntity(IssuePlanEntity entity) {
        if (entity == null) return null;

        var ret = new IssuePlanDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<IssuePlanDTO> convertList(List<IssuePlanEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<IssuePlanDTO> convertPage(Page<IssuePlanEntity> entityPage) {
        return new PageResult<IssuePlanDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = issuePlanMapper.exists(
                new LambdaQueryWrapperX<IssuePlanEntity>()
                        .select(IssuePlanEntity::getId)
                        .eq(IssuePlanEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminIssuePlanUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = issuePlanMapper.exists(new LambdaQueryWrapperX<IssuePlanEntity>()
                // 并非原地更新
                .neIfPresent(IssuePlanEntity::getId, request.getId())
                // 编码相同
                .eq(IssuePlanEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
