package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminBudgetPoolListQuery;
import cc.uncarbon.module.coupon.model.request.AdminBudgetPoolUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.BudgetPoolDTO;

import java.util.Collection;

/**
 * 预算池
 */
public interface BudgetPoolService {

    /**
     * 后台管理-分页查询
     */
    PageResult<BudgetPoolDTO> adminList(AdminBudgetPoolListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminBudgetPoolUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminBudgetPoolUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    BudgetPoolDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    BudgetPoolDTO getNonnullById(Long id) throws NoRecordException;

}
