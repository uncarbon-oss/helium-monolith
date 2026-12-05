package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminTemplateListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateDTO;

import java.util.Collection;

/**
 * 优惠券母版
 */
public interface TemplateService {

    /**
     * 后台管理-分页查询
     */
    PageResult<TemplateDTO> adminList(AdminTemplateListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminTemplateUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminTemplateUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    TemplateDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    TemplateDTO getNonnullById(Long id) throws NoRecordException;

}
