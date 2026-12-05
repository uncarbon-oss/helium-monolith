package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.RedeemCodeEntity;
import cc.uncarbon.module.coupon.dal.mapper.RedeemCodeMapper;
import cc.uncarbon.module.coupon.model.query.AdminRedeemCodeListQuery;
import cc.uncarbon.module.coupon.model.request.AdminRedeemCodeUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.RedeemCodeDTO;
import cc.uncarbon.module.coupon.service.RedeemCodeService;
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
 * 兑换码（一码一用）
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class RedeemCodeServiceImpl implements RedeemCodeService {

    private static final String LOG_PREFIX = "[兑换码（一码一用）管理]";

    private final RedeemCodeMapper redeemCodeMapper;


    @Override
    public PageResult<RedeemCodeDTO> adminList(AdminRedeemCodeListQuery query) {
        Page<RedeemCodeEntity> entityPage = redeemCodeMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<RedeemCodeEntity>()
                        // 所属批次ID
                        .eqIfPresent(RedeemCodeEntity::getBatchId, query.getBatchId())
                        // 兑换码哈希值，不存明文
                        .eqIfPresent(RedeemCodeEntity::getCodeHash, query.getCodeHash())
                        // 兑换码后N位，客服核对用
                        .eqIfPresent(RedeemCodeEntity::getCodeSuffix, query.getCodeSuffix())
                        // 码状态 RedeemCodeStatusEnum
                        .eqIfPresent(RedeemCodeEntity::getStatus, query.getStatus())
                        // 兑换用户编号
                        .likeIfPresent(RedeemCodeEntity::getRedeemedUserNo, query.getRedeemedUserNo())
                        // 兑换时刻
                        .eqIfPresent(RedeemCodeEntity::getRedeemedAt, query.getRedeemedAt())
                        // 兑换得到的券实例ID
                        .eqIfPresent(RedeemCodeEntity::getInstanceId, query.getInstanceId())
                        // 时间区间
                        .betweenIfPresent(RedeemCodeEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(RedeemCodeEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminRedeemCodeUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new RedeemCodeEntity();
        BeanUtil.copyProperties(request, entity);

        redeemCodeMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminRedeemCodeUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new RedeemCodeEntity();
        BeanUtil.copyProperties(request, entity);

        redeemCodeMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        redeemCodeMapper.deleteByIds(ids);
    }

    @Override
    public RedeemCodeDTO getById(Long id) {
        if (id == null) return null;
        var entity = redeemCodeMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public RedeemCodeDTO getNonnullById(Long id) throws NoRecordException {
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
    private RedeemCodeDTO convertEntity(RedeemCodeEntity entity) {
        if (entity == null) return null;

        var ret = new RedeemCodeDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<RedeemCodeDTO> convertList(List<RedeemCodeEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<RedeemCodeDTO> convertPage(Page<RedeemCodeEntity> entityPage) {
        return new PageResult<RedeemCodeDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = redeemCodeMapper.exists(
                new LambdaQueryWrapperX<RedeemCodeEntity>()
                        .select(RedeemCodeEntity::getId)
                        .eq(RedeemCodeEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminRedeemCodeUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = redeemCodeMapper.exists(new LambdaQueryWrapperX<RedeemCodeEntity>()
                // 并非原地更新
                .neIfPresent(RedeemCodeEntity::getId, request.getId())
                // 编码相同
                .eq(RedeemCodeEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
