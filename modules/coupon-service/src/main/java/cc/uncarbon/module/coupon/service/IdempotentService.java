package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminIdempotentListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIdempotentUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IdempotentDTO;

import java.util.Collection;

/**
 * 开放API幂等记录
 */
public interface IdempotentService {

    /**
     * 后台管理-分页查询
     */
    PageResult<IdempotentDTO> adminList(AdminIdempotentListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminIdempotentUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminIdempotentUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    IdempotentDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    IdempotentDTO getNonnullById(Long id) throws NoRecordException;

}
