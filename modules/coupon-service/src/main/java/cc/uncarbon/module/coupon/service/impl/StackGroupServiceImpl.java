package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.StackGroupEntity;
import cc.uncarbon.module.coupon.dal.mapper.StackGroupMapper;
import cc.uncarbon.module.coupon.model.query.AdminStackGroupListQuery;
import cc.uncarbon.module.coupon.model.request.AdminStackGroupUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.StackGroupDTO;
import cc.uncarbon.module.coupon.service.StackGroupService;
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
 * 叠加分组
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class StackGroupServiceImpl implements StackGroupService {

    private static final String LOG_PREFIX = "[叠加分组管理]";

    private final StackGroupMapper stackGroupMapper;


    @Override
    public PageResult<StackGroupDTO> adminList(AdminStackGroupListQuery query) {
        Page<StackGroupEntity> entityPage = stackGroupMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<StackGroupEntity>()
                        // 所属业务线ID
                        .eqIfPresent(StackGroupEntity::getBizLineId, query.getBizLineId())
                        // 分组编码，如 grp_shop
                        .likeIfPresent(StackGroupEntity::getCode, query.getCode())
                        // 分组名称
                        .likeIfPresent(StackGroupEntity::getName, query.getName())
                        // 组内每单最多使用张数
                        .eqIfPresent(StackGroupEntity::getMaxPerOrder, query.getMaxPerOrder())
                        // 时间区间
                        .betweenIfPresent(StackGroupEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(StackGroupEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminStackGroupUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new StackGroupEntity();
        BeanUtil.copyProperties(request, entity);

        stackGroupMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminStackGroupUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new StackGroupEntity();
        BeanUtil.copyProperties(request, entity);

        stackGroupMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        stackGroupMapper.deleteByIds(ids);
    }

    @Override
    public StackGroupDTO getById(Long id) {
        if (id == null) return null;
        var entity = stackGroupMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public StackGroupDTO getNonnullById(Long id) throws NoRecordException {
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
    private StackGroupDTO convertEntity(StackGroupEntity entity) {
        if (entity == null) return null;

        var ret = new StackGroupDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<StackGroupDTO> convertList(List<StackGroupEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<StackGroupDTO> convertPage(Page<StackGroupEntity> entityPage) {
        return new PageResult<StackGroupDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = stackGroupMapper.exists(
                new LambdaQueryWrapperX<StackGroupEntity>()
                        .select(StackGroupEntity::getId)
                        .eq(StackGroupEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminStackGroupUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = stackGroupMapper.exists(new LambdaQueryWrapperX<StackGroupEntity>()
                // 并非原地更新
                .neIfPresent(StackGroupEntity::getId, request.getId())
                // 编码相同
                .eq(StackGroupEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
