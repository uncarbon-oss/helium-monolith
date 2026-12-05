package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminBudgetLogListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBudgetLogUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BudgetLogDTO;

import java.util.Collection;

/**
 * 预算流水（只追加）
 */
public interface BudgetLogService {

    /**
     * 后台管理-分页查询
     */
    PageResult<BudgetLogDTO> adminList(AdminBudgetLogListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminBudgetLogUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminBudgetLogUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    BudgetLogDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    BudgetLogDTO getNonnullById(Long id) throws NoRecordException;

}
