package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminTagNamespaceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminTagNamespaceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.TagNamespaceDTO;

import java.util.Collection;

/**
 * 标签命名空间登记
 */
public interface TagNamespaceService {

    /**
     * 后台管理-分页查询
     */
    PageResult<TagNamespaceDTO> adminList(AdminTagNamespaceListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminTagNamespaceUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminTagNamespaceUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    TagNamespaceDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    TagNamespaceDTO getNonnullById(Long id) throws NoRecordException;

}
