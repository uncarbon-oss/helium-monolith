package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminUsageRefundLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageRefundLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageRefundLogDTO;

import java.util.Collection;

/**
 * 退款流水（一笔退款 × 一张券一行）
 */
public interface UsageRefundLogService {

    /**
     * 后台管理-分页查询
     */
    PageResult<UsageRefundLogDTO> adminList(AdminUsageRefundLogListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminUsageRefundLogUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminUsageRefundLogUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    UsageRefundLogDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    UsageRefundLogDTO getNonnullById(Long id) throws NoRecordException;

}
