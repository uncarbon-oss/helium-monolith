package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminIssuePlanListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIssuePlanUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IssuePlanDTO;

import java.util.Collection;

/**
 * 投放计划
 */
public interface IssuePlanService {

    /**
     * 后台管理-分页查询
     */
    PageResult<IssuePlanDTO> adminList(AdminIssuePlanListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminIssuePlanUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminIssuePlanUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    IssuePlanDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    IssuePlanDTO getNonnullById(Long id) throws NoRecordException;

}
