package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.TemplateEntity;
import cc.uncarbon.module.coupon.dal.mapper.TemplateMapper;
import cc.uncarbon.module.coupon.model.query.AdminTemplateListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateDTO;
import cc.uncarbon.module.coupon.service.TemplateService;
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
 * 优惠券母版
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TemplateServiceImpl implements TemplateService {

    private static final String LOG_PREFIX = "[优惠券母版管理]";

    private final TemplateMapper templateMapper;


    @Override
    public PageResult<TemplateDTO> adminList(AdminTemplateListQuery query) {
        Page<TemplateEntity> entityPage = templateMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<TemplateEntity>()
                        // 所属业务线ID
                        .eqIfPresent(TemplateEntity::getBizLineId, query.getBizLineId())
                        // 母版编号
                        .likeIfPresent(TemplateEntity::getTemplateSn, query.getTemplateSn())
                        // 母版名称
                        .likeIfPresent(TemplateEntity::getName, query.getName())
                        // 母版描述
                        .likeIfPresent(TemplateEntity::getDescription, query.getDescription())
                        // 出券方 OwnerTypeEnum
                        .eqIfPresent(TemplateEntity::getOwnerType, query.getOwnerType())
                        // 店铺编号（业务方的值），平台券为空串
                        .likeIfPresent(TemplateEntity::getOwnerNo, query.getOwnerNo())
                        // 母版状态 TemplateStatusEnum
                        .eqIfPresent(TemplateEntity::getStatus, query.getStatus())
                        // 当前已发布版本ID
                        .eqIfPresent(TemplateEntity::getCurrentVersionId, query.getCurrentVersionId())
                        // 系统母版标识（1=是，表示退款补偿母版，不可被普通计划引用）
                        .eqIfPresent(TemplateEntity::getSystemTemplateFlag, query.getSystemTemplateFlag())
                        // 乐观锁版本号
                        .eqIfPresent(TemplateEntity::getRevision, query.getRevision())
                        // 时间区间
                        .betweenIfPresent(TemplateEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(TemplateEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminTemplateUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new TemplateEntity();
        BeanUtil.copyProperties(request, entity);

        templateMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminTemplateUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new TemplateEntity();
        BeanUtil.copyProperties(request, entity);

        templateMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        templateMapper.deleteByIds(ids);
    }

    @Override
    public TemplateDTO getById(Long id) {
        if (id == null) return null;
        var entity = templateMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public TemplateDTO getNonnullById(Long id) throws NoRecordException {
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
    private TemplateDTO convertEntity(TemplateEntity entity) {
        if (entity == null) return null;

        var ret = new TemplateDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<TemplateDTO> convertList(List<TemplateEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<TemplateDTO> convertPage(Page<TemplateEntity> entityPage) {
        return new PageResult<TemplateDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = templateMapper.exists(
                new LambdaQueryWrapperX<TemplateEntity>()
                        .select(TemplateEntity::getId)
                        .eq(TemplateEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminTemplateUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = templateMapper.exists(new LambdaQueryWrapperX<TemplateEntity>()
                // 并非原地更新
                .neIfPresent(TemplateEntity::getId, request.getId())
                // 编码相同
                .eq(TemplateEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
