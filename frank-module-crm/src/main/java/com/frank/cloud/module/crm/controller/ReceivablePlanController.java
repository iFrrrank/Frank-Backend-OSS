package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.vo.ReceivablePlanSaveReqVO;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.ReceivablePlanService;
import com.frank.cloud.module.crm.service.ReceivableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - CRM 回款计划")
@RestController
@RequestMapping("/crm/receivable-plan")
@Validated
public class ReceivablePlanController {

    @Resource
    private ReceivablePlanService receivablePlanService;

    @Resource
    private ReceivableService receivableService;

    @Resource
    private ContractService contractService;

    @Resource
    private CustomerService customerService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建回款计划
     *
     * @param createReqVO 创建回款计划请求
     * @return 回款计划 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建回款计划")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:create')")
    public CommonResult<Long> createReceivablePlan(@Valid @RequestBody ReceivablePlanSaveReqVO createReqVO) {
        return success(receivablePlanService.createReceivablePlan(createReqVO));
    }

    /**
     * 更新回款计划
     *
     * @param updateReqVO 更新回款计划请求
     * @return 更新回款计划是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新回款计划")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:update')")
    public CommonResult<Boolean> updateReceivablePlan(@Valid @RequestBody ReceivablePlanSaveReqVO updateReqVO) {
        receivablePlanService.updateReceivablePlan(updateReqVO);
        return success(true);
    }

    /**
     * 删除回款计划
     *
     * @param id 回款计划 Id
     * @return 删除回款计划是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除回款计划")
    @Parameter(name = "id", description = "回款计划 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:delete')")
    public CommonResult<Boolean> deleteReceivablePlan(@RequestParam("id") Long id) {
        receivablePlanService.deleteReceivablePlan(id);
        return success(true);
    }
}
