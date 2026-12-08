package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.InstanceEntity;
import cc.uncarbon.module.coupon.dal.mapper.InstanceMapper;
import cc.uncarbon.module.coupon.model.query.AdminInstanceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminInstanceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.InstanceDTO;
import cc.uncarbon.module.coupon.service.InstanceService;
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
 * 券实例
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class InstanceServiceImpl implements InstanceService {

    private static final String LOG_PREFIX = "[券实例管理]";

    private final InstanceMapper instanceMapper;


    @Override
    public PageResult<InstanceDTO> adminList(AdminInstanceListQuery query) {
        Page<InstanceEntity> entityPage = instanceMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<InstanceEntity>()
                        // 所属业务线ID
                        .eqIfPresent(InstanceEntity::getBizLineId, query.getBizLineId())
                        // 用户编号
                        .likeIfPresent(InstanceEntity::getUserNo, query.getUserNo())
                        // 母版ID
                        .eqIfPresent(InstanceEntity::getTemplateId, query.getTemplateId())
                        // 母版版本ID
                        .eqIfPresent(InstanceEntity::getTemplateVersionId, query.getTemplateVersionId())
                        // 投放计划ID
                        .eqIfPresent(InstanceEntity::getPlanId, query.getPlanId())
                        // 预算池ID（发放时确定）
                        .eqIfPresent(InstanceEntity::getBudgetPoolId, query.getBudgetPoolId())
                        // 该用户在该计划下领取的第几张，从1递增
                        .eqIfPresent(InstanceEntity::getReceiveSeq, query.getReceiveSeq())
                        // 发放渠道 IssueChannelEnum
                        .eqIfPresent(InstanceEntity::getIssueChannel, query.getIssueChannel())
                        // 发放请求号
                        .likeIfPresent(InstanceEntity::getIssueRequestNo, query.getIssueRequestNo())
                        // 同一发放请求内的序号，从1递增
                        .eqIfPresent(InstanceEntity::getIssueRequestSeq, query.getIssueRequestSeq())
                        // 券状态 CouponInstanceStatusEnum
                        .eqIfPresent(InstanceEntity::getStatus, query.getStatus())
                        // 作废原因 InvalidReasonEnum
                        .eqIfPresent(InstanceEntity::getInvalidReason, query.getInvalidReason())
                        // 优惠类型快照
                        .eqIfPresent(InstanceEntity::getCouponTypeSnapshot, query.getCouponTypeSnapshot())
                        // 计价节点快照
                        .eqIfPresent(InstanceEntity::getPricingNodeSnapshot, query.getPricingNodeSnapshot())
                        // 叠加分组ID快照
                        .eqIfPresent(InstanceEntity::getStackGroupIdSnapshot, query.getStackGroupIdSnapshot())
                        // 面额（分）：满减额或折扣封顶
                        .eqIfPresent(InstanceEntity::getFaceAmount, query.getFaceAmount())
                        // 使用门槛快照（分）
                        .eqIfPresent(InstanceEntity::getThresholdAmountSnapshot, query.getThresholdAmountSnapshot())
                        // 生效时刻
                        .eqIfPresent(InstanceEntity::getEffectiveAt, query.getEffectiveAt())
                        // 到期时刻（已按封顶时刻截断）
                        .eqIfPresent(InstanceEntity::getExpireAt, query.getExpireAt())
                        // 完整规则快照（含范围规则），只读
                        .eqIfPresent(InstanceEntity::getRuleSnapshot, query.getRuleSnapshot())
                        // 补偿券对应的原券ID
                        .eqIfPresent(InstanceEntity::getSourceInstanceId, query.getSourceInstanceId())
                        // 补偿券对应的原核销单ID
                        .eqIfPresent(InstanceEntity::getSourceUsageId, query.getSourceUsageId())
                        // 补偿深度
                        .eqIfPresent(InstanceEntity::getCompensationDepth, query.getCompensationDepth())
                        // 当前占用该券的核销单ID
                        .eqIfPresent(InstanceEntity::getCurrentUsageId, query.getCurrentUsageId())
                        // 锁定时刻
                        .eqIfPresent(InstanceEntity::getLockedAt, query.getLockedAt())
                        // 使用时刻
                        .eqIfPresent(InstanceEntity::getUsedAt, query.getUsedAt())
                        // 过期或作废后，预算是否已释放
                        .eqIfPresent(InstanceEntity::getBudgetReleasedFlag, query.getBudgetReleasedFlag())
                        // 时间区间
                        .betweenIfPresent(InstanceEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(InstanceEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminInstanceUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new InstanceEntity();
        BeanUtil.copyProperties(request, entity);

        instanceMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminInstanceUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new InstanceEntity();
        BeanUtil.copyProperties(request, entity);

        instanceMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        instanceMapper.deleteByIds(ids);
    }

    @Override
    public InstanceDTO getById(Long id) {
        if (id == null) return null;
        var entity = instanceMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public InstanceDTO getNonnullById(Long id) throws NoRecordException {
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
    private InstanceDTO convertEntity(InstanceEntity entity) {
        if (entity == null) return null;

        var ret = new InstanceDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<InstanceDTO> convertList(List<InstanceEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<InstanceDTO> convertPage(Page<InstanceEntity> entityPage) {
        return new PageResult<InstanceDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = instanceMapper.exists(
                new LambdaQueryWrapperX<InstanceEntity>()
                        .select(InstanceEntity::getId)
                        .eq(InstanceEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminInstanceUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = instanceMapper.exists(new LambdaQueryWrapperX<InstanceEntity>()
                // 并非原地更新
                .neIfPresent(InstanceEntity::getId, request.getId())
                // 编码相同
                .eq(InstanceEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
