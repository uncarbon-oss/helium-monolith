package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminUsageItemListQuery;
import cc.uncarbon.module.coupon.model.request.AdminUsageItemUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.UsageItemDTO;

import java.util.Collection;

/**
 * 核销明细（一张券一行）
 */
public interface UsageItemService {

    /**
     * 后台管理-分页查询
     */
    PageResult<UsageItemDTO> adminList(AdminUsageItemListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminUsageItemUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminUsageItemUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    UsageItemDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    UsageItemDTO getNonnullById(Long id) throws NoRecordException;

}
