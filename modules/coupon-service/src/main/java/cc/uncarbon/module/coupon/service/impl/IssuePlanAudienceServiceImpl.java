package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.IssuePlanAudienceEntity;
import cc.uncarbon.module.coupon.dal.mapper.IssuePlanAudienceMapper;
import cc.uncarbon.module.coupon.model.query.AdminIssuePlanAudienceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIssuePlanAudienceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IssuePlanAudienceDTO;
import cc.uncarbon.module.coupon.service.IssuePlanAudienceService;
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
 * 投放计划可领人群规则
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IssuePlanAudienceServiceImpl implements IssuePlanAudienceService {

    private static final String LOG_PREFIX = "[投放计划可领人群规则管理]";

    private final IssuePlanAudienceMapper issuePlanAudienceMapper;


    @Override
    public PageResult<IssuePlanAudienceDTO> adminList(AdminIssuePlanAudienceListQuery query) {
        Page<IssuePlanAudienceEntity> entityPage = issuePlanAudienceMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<IssuePlanAudienceEntity>()
                        // 所属投放计划ID
                        .eqIfPresent(IssuePlanAudienceEntity::getPlanId, query.getPlanId())
                        // 规则类型 AudienceRuleKindEnum
                        .eqIfPresent(IssuePlanAudienceEntity::getRuleKind, query.getRuleKind())
                        // 用户分群标签，如 user_seg:new
                        .likeIfPresent(IssuePlanAudienceEntity::getTag, query.getTag())
                        // 时间区间
                        .betweenIfPresent(IssuePlanAudienceEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(IssuePlanAudienceEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminIssuePlanAudienceUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new IssuePlanAudienceEntity();
        BeanUtil.copyProperties(request, entity);

        issuePlanAudienceMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminIssuePlanAudienceUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new IssuePlanAudienceEntity();
        BeanUtil.copyProperties(request, entity);

        issuePlanAudienceMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        issuePlanAudienceMapper.deleteByIds(ids);
    }

    @Override
    public IssuePlanAudienceDTO getById(Long id) {
        if (id == null) return null;
        var entity = issuePlanAudienceMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public IssuePlanAudienceDTO getNonnullById(Long id) throws NoRecordException {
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
    private IssuePlanAudienceDTO convertEntity(IssuePlanAudienceEntity entity) {
        if (entity == null) return null;

        var ret = new IssuePlanAudienceDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<IssuePlanAudienceDTO> convertList(List<IssuePlanAudienceEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<IssuePlanAudienceDTO> convertPage(Page<IssuePlanAudienceEntity> entityPage) {
        return new PageResult<IssuePlanAudienceDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = issuePlanAudienceMapper.exists(
                new LambdaQueryWrapperX<IssuePlanAudienceEntity>()
                        .select(IssuePlanAudienceEntity::getId)
                        .eq(IssuePlanAudienceEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminIssuePlanAudienceUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = issuePlanAudienceMapper.exists(new LambdaQueryWrapperX<IssuePlanAudienceEntity>()
                // 并非原地更新
                .neIfPresent(IssuePlanAudienceEntity::getId, request.getId())
                // 编码相同
                .eq(IssuePlanAudienceEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
