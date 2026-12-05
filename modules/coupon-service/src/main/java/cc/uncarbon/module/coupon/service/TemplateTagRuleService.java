package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminTemplateTagRuleListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTemplateTagRuleUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TemplateTagRuleDTO;

import java.util.Collection;

/**
 * 母版版本适用范围规则
 */
public interface TemplateTagRuleService {

    /**
     * 后台管理-分页查询
     */
    PageResult<TemplateTagRuleDTO> adminList(AdminTemplateTagRuleListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminTemplateTagRuleUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminTemplateTagRuleUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    TemplateTagRuleDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    TemplateTagRuleDTO getNonnullById(Long id) throws NoRecordException;

}
