package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminEventOutboxListQuery;
import cc.uncarbon.module.coupon.model.request.AdminEventOutboxUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.EventOutboxDTO;

import java.util.Collection;

/**
 * 事件发件箱
 */
public interface EventOutboxService {

    /**
     * 后台管理-分页查询
     */
    PageResult<EventOutboxDTO> adminList(AdminEventOutboxListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminEventOutboxUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminEventOutboxUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    EventOutboxDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    EventOutboxDTO getNonnullById(Long id) throws NoRecordException;

}
