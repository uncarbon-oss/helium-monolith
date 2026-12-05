package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminAppCredentialListQuery;
import cc.uncarbon.module.coupon.model.request.AdminAppCredentialUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.AppCredentialDTO;

import java.util.Collection;

/**
 * 开放API凭证
 */
public interface AppCredentialService {

    /**
     * 后台管理-分页查询
     */
    PageResult<AppCredentialDTO> adminList(AdminAppCredentialListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminAppCredentialUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminAppCredentialUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    AppCredentialDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    AppCredentialDTO getNonnullById(Long id) throws NoRecordException;

}
