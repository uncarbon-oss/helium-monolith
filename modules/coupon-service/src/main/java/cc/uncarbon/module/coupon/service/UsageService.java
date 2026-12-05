package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminUsageListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageDTO;

import java.util.Collection;

/**
 * 核销单（一个订单一行）
 */
public interface UsageService {

    /**
     * 后台管理-分页查询
     */
    PageResult<UsageDTO> adminList(AdminUsageListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminUsageUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminUsageUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    UsageDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    UsageDTO getNonnullById(Long id) throws NoRecordException;

}
