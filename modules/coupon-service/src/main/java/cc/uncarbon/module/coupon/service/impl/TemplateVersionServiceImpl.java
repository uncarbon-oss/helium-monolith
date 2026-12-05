package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.TemplateVersionEntity;
import cc.uncarbon.module.coupon.dal.mapper.TemplateVersionMapper;
import cc.uncarbon.module.coupon.model.query.AdminTemplateVersionListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateVersionUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateVersionDTO;
import cc.uncarbon.module.coupon.service.TemplateVersionService;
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
 * 优惠券母版版本（发布后只读）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TemplateVersionServiceImpl implements TemplateVersionService {

    private static final String LOG_PREFIX = "[优惠券母版版本（发布后只读）管理]";

    private final TemplateVersionMapper templateVersionMapper;


    @Override
    public PageResult<TemplateVersionDTO> adminList(AdminTemplateVersionListQuery query) {
        Page<TemplateVersionEntity> entityPage = templateVersionMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<TemplateVersionEntity>()
                        // 所属母版ID
                        .eqIfPresent(TemplateVersionEntity::getTemplateId, query.getTemplateId())
                        // 版本序号，母版内从1递增
                        .eqIfPresent(TemplateVersionEntity::getVersionIndex, query.getVersionIndex())
                        // 版本状态 TemplateVersionStatusEnum
                        .eqIfPresent(TemplateVersionEntity::getStatus, query.getStatus())
                        // 优惠类型 CouponTypeEnum
                        .eqIfPresent(TemplateVersionEntity::getCouponType, query.getCouponType())
                        // 优惠类型 CouponTypeEnum
                        .eqIfPresent(TemplateVersionEntity::getCouponType, query.getCouponType())
                        // 使用门槛（分）
                        .eqIfPresent(TemplateVersionEntity::getThresholdAmount, query.getThresholdAmount())
                        // 满减额（分），满减券必填
                        .eqIfPresent(TemplateVersionEntity::getDiscountAmount, query.getDiscountAmount())
                        // 折扣率千分比，800表示8折，折扣券必填
                        .eqIfPresent(TemplateVersionEntity::getDiscountRatePermille, query.getDiscountRatePermille())
                        // 折扣封顶（分），折扣券必填
                        .eqIfPresent(TemplateVersionEntity::getMaxDiscountAmount, query.getMaxDiscountAmount())
                        // 用券后最低实付（分）
                        .eqIfPresent(TemplateVersionEntity::getMinPayAmount, query.getMinPayAmount())
                        // 允许0元单：0=否 1=是（需白名单权限）
                        .eqIfPresent(TemplateVersionEntity::getAllowZeroPayFlag, query.getAllowZeroPayFlag())
                        // 发放时指定面额：0=否 1=是（仅系统补偿母版）
                        .eqIfPresent(TemplateVersionEntity::getDynamicFaceValueFlag, query.getDynamicFaceValueFlag())
                        // 有效期模式 ValidityModeEnum
                        .eqIfPresent(TemplateVersionEntity::getValidityMode, query.getValidityMode())
                        // 固定日期开始时刻
                        .eqIfPresent(TemplateVersionEntity::getValidStartAt, query.getValidStartAt())
                        // 固定日期结束时刻；两者取早模式下为封顶时刻
                        .eqIfPresent(TemplateVersionEntity::getValidEndAt, query.getValidEndAt())
                        // 领取后N的N
                        .eqIfPresent(TemplateVersionEntity::getRelativeValue, query.getRelativeValue())
                        // 领取后N的单位 ValidityUnitEnum
                        .eqIfPresent(TemplateVersionEntity::getRelativeUnit, query.getRelativeUnit())
                        // 日语义 DayBoundaryEnum
                        .eqIfPresent(TemplateVersionEntity::getDayBoundary, query.getDayBoundary())
                        // 领取后延迟生效秒数
                        .eqIfPresent(TemplateVersionEntity::getEffectiveDelaySeconds, query.getEffectiveDelaySeconds())
                        // 计价节点 PricingNodeEnum
                        .eqIfPresent(TemplateVersionEntity::getPricingNode, query.getPricingNode())
                        // 叠加分组ID
                        .eqIfPresent(TemplateVersionEntity::getStackGroupId, query.getStackGroupId())
                        // 同母版每单最多使用张数
                        .eqIfPresent(TemplateVersionEntity::getSelfStackMax, query.getSelfStackMax())
                        // 同一计价节点内的优先级，数值大者优先
                        .eqIfPresent(TemplateVersionEntity::getPriority, query.getPriority())
                        // 出资方 CostBearerEnum
                        .eqIfPresent(TemplateVersionEntity::getCostBearer, query.getCostBearer())
                        // 平台出资比例千分比
                        .eqIfPresent(TemplateVersionEntity::getPlatformSharePermille, query.getPlatformSharePermille())
                        // 部分退款策略覆盖：NULL=跟随业务线 1=不补偿 2=发补偿券
                        .eqIfPresent(TemplateVersionEntity::getPartialRefundPolicy, query.getPartialRefundPolicy())
                        // 可用时段快照（按北京时间），NULL表示全天可用
                        .eqIfPresent(TemplateVersionEntity::getUsableWindows, query.getUsableWindows())
                        // 变更说明
                        .likeIfPresent(TemplateVersionEntity::getChangeNote, query.getChangeNote())
                        // 提交审核人
                        .eqIfPresent(TemplateVersionEntity::getSubmittedBy, query.getSubmittedBy())
                        // 提交审核时刻
                        .eqIfPresent(TemplateVersionEntity::getSubmittedAt, query.getSubmittedAt())
                        // 审核人
                        .eqIfPresent(TemplateVersionEntity::getReviewedBy, query.getReviewedBy())
                        // 审核时刻
                        .eqIfPresent(TemplateVersionEntity::getReviewedAt, query.getReviewedAt())
                        // 发布时刻
                        .eqIfPresent(TemplateVersionEntity::getPublishedAt, query.getPublishedAt())
                        // 经济字段与范围规则的哈希值，发布时写入
                        .eqIfPresent(TemplateVersionEntity::getContentHash, query.getContentHash())
                        // 时间区间
                        .betweenIfPresent(TemplateVersionEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(TemplateVersionEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminTemplateVersionUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new TemplateVersionEntity();
        BeanUtil.copyProperties(request, entity);

        templateVersionMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminTemplateVersionUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new TemplateVersionEntity();
        BeanUtil.copyProperties(request, entity);

        templateVersionMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        templateVersionMapper.deleteByIds(ids);
    }

    @Override
    public TemplateVersionDTO getById(Long id) {
        if (id == null) return null;
        var entity = templateVersionMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public TemplateVersionDTO getNonnullById(Long id) throws NoRecordException {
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
    private TemplateVersionDTO convertEntity(TemplateVersionEntity entity) {
        if (entity == null) return null;

        var ret = new TemplateVersionDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<TemplateVersionDTO> convertList(List<TemplateVersionEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<TemplateVersionDTO> convertPage(Page<TemplateVersionEntity> entityPage) {
        return new PageResult<TemplateVersionDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = templateVersionMapper.exists(
                new LambdaQueryWrapperX<TemplateVersionEntity>()
                        .select(TemplateVersionEntity::getId)
                        .eq(TemplateVersionEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminTemplateVersionUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = templateVersionMapper.exists(new LambdaQueryWrapperX<TemplateVersionEntity>()
                // 并非原地更新
                .neIfPresent(TemplateVersionEntity::getId, request.getId())
                // 编码相同
                .eq(TemplateVersionEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
