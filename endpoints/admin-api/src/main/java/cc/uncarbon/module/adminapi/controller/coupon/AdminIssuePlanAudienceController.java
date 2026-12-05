package cc.uncarbon.module.adminapi.controller.coupon;


import cc.uncarbon.framework.helium.base.page.PageResult;
import cc.uncarbon.framework.helium.web.model.response.ApiResult;
import cc.uncarbon.module.commons.constant.ApiPathPrefix;
import cc.uncarbon.module.commons.constant.PermPattern;
import cc.uncarbon.module.commons.model.request.IdRequest;
import cc.uncarbon.module.commons.model.response.IdResponse;
import cc.uncarbon.module.commons.satoken.StpLoginType;
import cc.uncarbon.module.coupon.model.query.AdminIssuePlanAudienceListQuery;
import cc.uncarbon.module.coupon.model.request.AdminIssuePlanAudienceUpsertRequest;
import cc.uncarbon.module.coupon.model.valueobj.IssuePlanAudienceDTO;
import cc.uncarbon.module.coupon.service.IssuePlanAudienceService;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@Tag(name = "后台管理-" + AdminIssuePlanAudienceController.BIZ_TYPE)
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(value = ApiPathPrefix.ADMIN + "/v1/coupon/issue-plan-audience")
@SaCheckLogin(type = StpLoginType.ADMIN)
public class AdminIssuePlanAudienceController {

    /**
     * 权限码前缀
     */
    private static final String PERM_PREFIX = "coupon:issue-plan-audience:";
    static final String BIZ_TYPE = "投放计划可领人群规则管理";

    private final IssuePlanAudienceService issuePlanAudienceService;


    @SaCheckPermission(type = StpLoginType.ADMIN, value = PERM_PREFIX + PermPattern.READ)
    @Operation(summary = "分页查询")
    @PostMapping(value = "/list")
    public ApiResult<PageResult<IssuePlanAudienceDTO>> list(@RequestBody @Valid AdminIssuePlanAudienceListQuery query) {
        return ApiResult.success(issuePlanAudienceService.adminList(query));
    }

    @SaCheckPermission(type = StpLoginType.ADMIN, value = PERM_PREFIX + PermPattern.READ)
    @Operation(summary = "详情")
    @PostMapping(value = "/detail")
    public ApiResult<IssuePlanAudienceDTO> detail(@RequestBody @Valid IdRequest<Long> request) {
        return ApiResult.success(issuePlanAudienceService.getNonnullById(request.getId()));
    }

    @SaCheckPermission(type = StpLoginType.ADMIN, value = PERM_PREFIX + PermPattern.CREATE)
    @Operation(summary = "新增")
    @PostMapping(value = "/create")
    public ApiResult<IdResponse<Long>> create(@RequestBody @Valid AdminIssuePlanAudienceUpsertRequest request) {
        Long newId = issuePlanAudienceService.adminCreate(request);
        return ApiResult.success(new IdResponse<>(newId));
    }

    @SaCheckPermission(type = StpLoginType.ADMIN, value = PERM_PREFIX + PermPattern.UPDATE)
    @Operation(summary = "修改")
    @PostMapping(value = "/update")
    public ApiResult<Void> update(@RequestBody @Valid AdminIssuePlanAudienceUpsertRequest request) {
        issuePlanAudienceService.adminUpdate(request);
        return ApiResult.success();
    }

    @SaCheckPermission(type = StpLoginType.ADMIN, value = PERM_PREFIX + PermPattern.DELETE)
    @Operation(summary = "删除")
    @PostMapping(value = "/delete")
    public ApiResult<Void> delete(@RequestBody @Valid IdRequest<Long> request) {
        issuePlanAudienceService.adminDelete(Set.of(request.getId()));
        return ApiResult.success();
    }

}
