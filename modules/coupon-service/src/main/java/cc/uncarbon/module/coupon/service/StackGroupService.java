package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminStackGroupListQuery;
import cc.uncarbon.module.coupon.model.request.AdminStackGroupUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.StackGroupDTO;

import java.util.Collection;

/**
 * 叠加分组
 */
public interface StackGroupService {

    /**
     * 后台管理-分页查询
     */
    PageResult<StackGroupDTO> adminList(AdminStackGroupListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminStackGroupUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminStackGroupUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    StackGroupDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    StackGroupDTO getNonnullById(Long id) throws NoRecordException;

}
