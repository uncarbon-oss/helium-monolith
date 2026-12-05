package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminRedeemCodeListQuery;
import cc.uncarbon.module.coupon.model.request.AdminRedeemCodeUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.RedeemCodeDTO;

import java.util.Collection;

/**
 * 兑换码（一码一用）
 */
public interface RedeemCodeService {

    /**
     * 后台管理-分页查询
     */
    PageResult<RedeemCodeDTO> adminList(AdminRedeemCodeListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminRedeemCodeUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminRedeemCodeUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    RedeemCodeDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    RedeemCodeDTO getNonnullById(Long id) throws NoRecordException;

}
