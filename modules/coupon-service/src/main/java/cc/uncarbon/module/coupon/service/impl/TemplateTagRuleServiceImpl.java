package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.TemplateTagRuleEntity;
import cc.uncarbon.module.coupon.dal.mapper.TemplateTagRuleMapper;
import cc.uncarbon.module.coupon.model.query.AdminTemplateTagRuleListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateTagRuleUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateTagRuleDTO;
import cc.uncarbon.module.coupon.service.TemplateTagRuleService;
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
 * 母版版本适用范围规则
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TemplateTagRuleServiceImpl implements TemplateTagRuleService {

    private static final String LOG_PREFIX = "[母版版本适用范围规则管理]";

    private final TemplateTagRuleMapper templateTagRuleMapper;


    @Override
    public PageResult<TemplateTagRuleDTO> adminList(AdminTemplateTagRuleListQuery query) {
        Page<TemplateTagRuleEntity> entityPage = templateTagRuleMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<TemplateTagRuleEntity>()
                        // 所属母版版本ID
                        .eqIfPresent(TemplateTagRuleEntity::getVersionId, query.getVersionId())
                        // 规则类型 TagRuleKindEnum
                        .eqIfPresent(TemplateTagRuleEntity::getRuleKind, query.getRuleKind())
                        // 标签，如 cat:fresh、act:double11
                        .likeIfPresent(TemplateTagRuleEntity::getTag, query.getTag())
                        // 时间区间
                        .betweenIfPresent(TemplateTagRuleEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(TemplateTagRuleEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminTemplateTagRuleUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new TemplateTagRuleEntity();
        BeanUtil.copyProperties(request, entity);

        templateTagRuleMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminTemplateTagRuleUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new TemplateTagRuleEntity();
        BeanUtil.copyProperties(request, entity);

        templateTagRuleMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        templateTagRuleMapper.deleteByIds(ids);
    }

    @Override
    public TemplateTagRuleDTO getById(Long id) {
        if (id == null) return null;
        var entity = templateTagRuleMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public TemplateTagRuleDTO getNonnullById(Long id) throws NoRecordException {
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
    private TemplateTagRuleDTO convertEntity(TemplateTagRuleEntity entity) {
        if (entity == null) return null;

        var ret = new TemplateTagRuleDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<TemplateTagRuleDTO> convertList(List<TemplateTagRuleEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<TemplateTagRuleDTO> convertPage(Page<TemplateTagRuleEntity> entityPage) {
        return new PageResult<TemplateTagRuleDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = templateTagRuleMapper.exists(
                new LambdaQueryWrapperX<TemplateTagRuleEntity>()
                        .select(TemplateTagRuleEntity::getId)
                        .eq(TemplateTagRuleEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminTemplateTagRuleUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = templateTagRuleMapper.exists(new LambdaQueryWrapperX<TemplateTagRuleEntity>()
                // 并非原地更新
                .neIfPresent(TemplateTagRuleEntity::getId, request.getId())
                // 编码相同
                .eq(TemplateTagRuleEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
