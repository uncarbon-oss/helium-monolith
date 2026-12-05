package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminIssuePlanAudienceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIssuePlanAudienceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IssuePlanAudienceDTO;

import java.util.Collection;

/**
 * 投放计划可领人群规则
 */
public interface IssuePlanAudienceService {

    /**
     * 后台管理-分页查询
     */
    PageResult<IssuePlanAudienceDTO> adminList(AdminIssuePlanAudienceListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminIssuePlanAudienceUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminIssuePlanAudienceUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    IssuePlanAudienceDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    IssuePlanAudienceDTO getNonnullById(Long id) throws NoRecordException;

}
