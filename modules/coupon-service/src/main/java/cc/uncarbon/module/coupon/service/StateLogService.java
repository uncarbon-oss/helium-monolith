package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminStateLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminStateLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.StateLogDTO;

import java.util.Collection;

/**
 * 状态变更流水（只记资金相关与异常流转）
 */
public interface StateLogService {

    /**
     * 后台管理-分页查询
     */
    PageResult<StateLogDTO> adminList(AdminStateLogListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminStateLogUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminStateLogUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    StateLogDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    StateLogDTO getNonnullById(Long id) throws NoRecordException;

}
