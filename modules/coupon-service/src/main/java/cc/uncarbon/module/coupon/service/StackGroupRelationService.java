package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminStackGroupRelationListQuery;
import cc.uncarbon.module.coupon.model.request.AdminStackGroupRelationUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.StackGroupRelationDTO;

import java.util.Collection;

/**
 * 叠加分组可同享关系（无记录即互斥）
 */
public interface StackGroupRelationService {

    /**
     * 后台管理-分页查询
     */
    PageResult<StackGroupRelationDTO> adminList(AdminStackGroupRelationListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminStackGroupRelationUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminStackGroupRelationUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    StackGroupRelationDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    StackGroupRelationDTO getNonnullById(Long id) throws NoRecordException;

}
