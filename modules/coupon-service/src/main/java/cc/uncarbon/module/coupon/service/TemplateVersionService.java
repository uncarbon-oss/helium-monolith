package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminTemplateVersionListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateVersionUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateVersionDTO;

import java.util.Collection;

/**
 * 优惠券母版版本（发布后只读）
 */
public interface TemplateVersionService {

    /**
     * 后台管理-分页查询
     */
    PageResult<TemplateVersionDTO> adminList(AdminTemplateVersionListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminTemplateVersionUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminTemplateVersionUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    TemplateVersionDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    TemplateVersionDTO getNonnullById(Long id) throws NoRecordException;

}
