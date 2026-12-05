package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.TagNamespaceEntity;
import cc.uncarbon.module.coupon.dal.mapper.TagNamespaceMapper;
import cc.uncarbon.module.coupon.model.query.AdminTagNamespaceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTagNamespaceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TagNamespaceDTO;
import cc.uncarbon.module.coupon.service.TagNamespaceService;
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
 * 标签命名空间登记
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TagNamespaceServiceImpl implements TagNamespaceService {

    private static final String LOG_PREFIX = "[标签命名空间登记管理]";

    private final TagNamespaceMapper tagNamespaceMapper;


    @Override
    public PageResult<TagNamespaceDTO> adminList(AdminTagNamespaceListQuery query) {
        Page<TagNamespaceEntity> entityPage = tagNamespaceMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<TagNamespaceEntity>()
                        // 所属业务线ID
                        .eqIfPresent(TagNamespaceEntity::getBizLineId, query.getBizLineId())
                        // 命名空间编码，如 cat、shop、brand、act、user_seg
                        .likeIfPresent(TagNamespaceEntity::getCode, query.getCode())
                        // 说明
                        .likeIfPresent(TagNamespaceEntity::getDescription, query.getDescription())
                        // 时间区间
                        .betweenIfPresent(TagNamespaceEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(TagNamespaceEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminTagNamespaceUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new TagNamespaceEntity();
        BeanUtil.copyProperties(request, entity);

        tagNamespaceMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminTagNamespaceUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new TagNamespaceEntity();
        BeanUtil.copyProperties(request, entity);

        tagNamespaceMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        tagNamespaceMapper.deleteByIds(ids);
    }

    @Override
    public TagNamespaceDTO getById(Long id) {
        if (id == null) return null;
        var entity = tagNamespaceMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public TagNamespaceDTO getNonnullById(Long id) throws NoRecordException {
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
    private TagNamespaceDTO convertEntity(TagNamespaceEntity entity) {
        if (entity == null) return null;

        var ret = new TagNamespaceDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<TagNamespaceDTO> convertList(List<TagNamespaceEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<TagNamespaceDTO> convertPage(Page<TagNamespaceEntity> entityPage) {
        return new PageResult<TagNamespaceDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = tagNamespaceMapper.exists(
                new LambdaQueryWrapperX<TagNamespaceEntity>()
                        .select(TagNamespaceEntity::getId)
                        .eq(TagNamespaceEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminTagNamespaceUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = tagNamespaceMapper.exists(new LambdaQueryWrapperX<TagNamespaceEntity>()
                // 并非原地更新
                .neIfPresent(TagNamespaceEntity::getId, request.getId())
                // 编码相同
                .eq(TagNamespaceEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
