package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminInstanceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminInstanceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.InstanceDTO;

import java.util.Collection;

/**
 * 券实例
 */
public interface InstanceService {

    /**
     * 后台管理-分页查询
     */
    PageResult<InstanceDTO> adminList(AdminInstanceListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminInstanceUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminInstanceUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    InstanceDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    InstanceDTO getNonnullById(Long id) throws NoRecordException;

}
