package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminBizLineListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBizLineUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BizLineDTO;

import java.util.Collection;

/**
 * 业务线
 */
public interface BizLineService {

    /**
     * 后台管理-分页查询
     */
    PageResult<BizLineDTO> adminList(AdminBizLineListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminBizLineUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminBizLineUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    BizLineDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    BizLineDTO getNonnullById(Long id) throws NoRecordException;

}
