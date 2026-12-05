package cc.uncarbon.module.coupon.service.impl;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.db.mybatisplus.conditions.query.LambdaQueryWrapperX;
import cc.uncarbon.module.commons.constant.SQLSegment;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.dal.entity.BizLineEntity;
import cc.uncarbon.module.coupon.dal.mapper.BizLineMapper;
import cc.uncarbon.module.coupon.model.query.AdminBizLineListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBizLineUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BizLineDTO;
import cc.uncarbon.module.coupon.service.BizLineService;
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
 * 业务线
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BizLineServiceImpl implements BizLineService {

    private static final String LOG_PREFIX = "[业务线管理]";

    private final BizLineMapper bizLineMapper;


    @Override
    public PageResult<BizLineDTO> adminList(AdminBizLineListQuery query) {
        Page<BizLineEntity> entityPage = bizLineMapper.selectPage(
                new Page<>(query.getPageNum(), query.getPageSize()),
                new LambdaQueryWrapperX<BizLineEntity>()
                        // 业务线编码，开放API与Redis键使用
                        .likeIfPresent(BizLineEntity::getCode, query.getCode())
                        // 业务线名称
                        .likeIfPresent(BizLineEntity::getName, query.getName())
                        // 币种
                        .eqIfPresent(BizLineEntity::getCurrency, query.getCurrency())
                        // 锁券超时秒数
                        .eqIfPresent(BizLineEntity::getLockTimeoutSeconds, query.getLockTimeoutSeconds())
                        // 部分退款默认策略 PartialRefundPolicyEnum
                        .eqIfPresent(BizLineEntity::getPartialRefundPolicy, query.getPartialRefundPolicy())
                        // 补偿券最小面额（分），低于此值不补发
                        .eqIfPresent(BizLineEntity::getMinCompensationAmount, query.getMinCompensationAmount())
                        // 兜底预算池ID，原券预算池不足时补偿券改由此池承担；NULL表示无兜底，此时不补发
                        .eqIfPresent(BizLineEntity::getFallbackBudgetPoolId, query.getFallbackBudgetPoolId())
                        // 事件回调地址
                        .likeIfPresent(BizLineEntity::getWebhookUrl, query.getWebhookUrl())
                        // 状态 EnabledStatusEnum
                        .eqIfPresent(BizLineEntity::getStatus, query.getStatus())
                        // 时间区间
                        .betweenIfPresent(BizLineEntity::getCreatedAt, query.getBeginAt(), query.getEndAt())
                        // 排序
                        .orderByDesc(BizLineEntity::getId)
        );
        return convertPage(entityPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long adminCreate(AdminBizLineUpsertRequest request) {
        log.info(LOG_PREFIX + "新增 >> {}", request);
        checkRepeat(request);

        request.setId(null);
        var entity = new BizLineEntity();
        BeanUtil.copyProperties(request, entity);

        bizLineMapper.insert(entity);
        return entity.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminUpdate(AdminBizLineUpsertRequest request) {
        log.info(LOG_PREFIX + "修改 >> {}", request);
        checkExistence(request.getId());
        checkRepeat(request);

        var entity = new BizLineEntity();
        BeanUtil.copyProperties(request, entity);

        bizLineMapper.updateById(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void adminDelete(Collection<Long> ids) {
        log.info(LOG_PREFIX + "删除 >> {}", ids);
        bizLineMapper.deleteByIds(ids);
    }

    @Override
    public BizLineDTO getById(Long id) {
        if (id == null) return null;
        var entity = bizLineMapper.selectById(id);
        return convertEntity(entity);
    }

    @Override
    public BizLineDTO getNonnullById(Long id) throws NoRecordException {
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
    private BizLineDTO convertEntity(BizLineEntity entity) {
        if (entity == null) return null;

        var ret = new BizLineDTO();
        BeanUtil.copyProperties(entity, ret);
        // 按需改写字段
        return ret;
    }

    /**
     * 实体转值对象
     */
    private List<BizLineDTO> convertList(List<BizLineEntity> entityList) {
        if (CollUtil.isEmpty(entityList)) {
            return List.of();
        }
        return entityList.stream().map(this::convertEntity).toList();
    }

    /**
     * 实体转值对象
     */
    private PageResult<BizLineDTO> convertPage(Page<BizLineEntity> entityPage) {
        return new PageResult<BizLineDTO>()
                .setCurrent(entityPage.getCurrent())
                .setSize(entityPage.getSize())
                .setTotal(entityPage.getTotal())
                .setRecords(convertList(entityPage.getRecords()));
    }

    /**
     * 检查是否存在
     */
    private void checkExistence(Long id) {
        boolean exists = bizLineMapper.exists(
                new LambdaQueryWrapperX<BizLineEntity>()
                        .select(BizLineEntity::getId)
                        .eq(BizLineEntity::getId, id)
                        .last(SQLSegment.LIMIT_1)
        );
        NoRecordException.throwIfFalse(exists);
    }

    /**
     * 检查是否存在重复
     */
    private void checkRepeat(AdminBizLineUpsertRequest request) {
        /*
        视业务解禁、修改本段代码
        boolean exists = bizLineMapper.exists(new LambdaQueryWrapperX<BizLineEntity>()
                // 并非原地更新
                .neIfPresent(BizLineEntity::getId, request.getId())
                // 编码相同
                .eq(BizLineEntity::getCode, request.getCode())
                .last(SQLSegment.LIMIT_1)
        );
        HasRepeatRecordException.throwIfTrue(exists, "已存在相同的编码");
        */
    }

}
