package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminRedeemBatchListQuery;
import cc.uncarbon.module.coupon.model.request.AdminRedeemBatchUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.RedeemBatchDTO;

import java.util.Collection;

/**
 * 兑换码批次
 */
public interface RedeemBatchService {

    /**
     * 后台管理-分页查询
     */
    PageResult<RedeemBatchDTO> adminList(AdminRedeemBatchListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminRedeemBatchUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminRedeemBatchUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    RedeemBatchDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    RedeemBatchDTO getNonnullById(Long id) throws NoRecordException;

}
