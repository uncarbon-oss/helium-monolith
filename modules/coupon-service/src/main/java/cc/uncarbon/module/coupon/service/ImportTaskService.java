package cc.uncarbon.module.coupon.service;

import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.module.commons.exception.NoRecordException;
import cc.uncarbon.module.coupon.model.query.AdminImportTaskListQuery;
import cc.uncarbon.module.coupon.model.request.AdminImportTaskUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.ImportTaskDTO;

import java.util.Collection;

/**
 * 批量导入发放任务
 */
public interface ImportTaskService {

    /**
     * 后台管理-分页查询
     */
    PageResult<ImportTaskDTO> adminList(AdminImportTaskListQuery query);

    /**
     * 后台管理-新增
     */
    Long adminCreate(AdminImportTaskUpsertRequest request);

    /**
     * 后台管理-修改
     */
    void adminUpdate(AdminImportTaskUpsertRequest request);

    /**
     * 后台管理-删除
     */
    void adminDelete(Collection<Long> ids);

    /**
     * 根据 ID 取详情
     */
    ImportTaskDTO getById(Long id);

    /**
     * 根据 ID 取详情，未取到会抛出 {@link NoRecordException}
     */
    ImportTaskDTO getNonnullById(Long id) throws NoRecordException;

}
