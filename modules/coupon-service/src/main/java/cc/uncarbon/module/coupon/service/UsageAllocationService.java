package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminUsageAllocationListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageAllocationUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageAllocationDTO;

import java.util.Collection;

/**
 * 分摊明细（一张券在一个订单行上一行）
 */
public interface UsageAllocationService {

    /**
     * 后台管理-分页查询
     */
    PageResult<UsageAllocationDTO> adminList(AdminUsageAllocationListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminUsageAllocationUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminUsageAllocationUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    UsageAllocationDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    UsageAllocationDTO getNonnullById(Long id) throws NoRecordException;

}
