package com.frank.cloud.module.erp.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.erp.entity.ErpAccountDO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountRespVO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountSaveReqVO;
import com.frank.cloud.module.erp.service.ErpAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - ERP 结算账户")
@RestController
@RequestMapping("/erp/account")
@Validated
public class ErpAccountController {

    @Resource
    private ErpAccountService accountService;

    /**
     * 创建结算账户
     *
     * @param createReqVO 创建结算账户请求
     * @return 结算账户 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建结算账户")
    @PreAuthorize("@ss.hasPermission('erp:account:create')")
    public CommonResult<Long> createAccount(@Valid @RequestBody ErpAccountSaveReqVO createReqVO) {
        return success(accountService.createAccount(createReqVO));
    }

    /**
     * 更新结算账户
     *
     * @param updateReqVO 更新结算账户请求
     * @return 更新结算账户是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新结算账户")
    @PreAuthorize("@ss.hasPermission('erp:account:update')")
    public CommonResult<Boolean> updateAccount(@Valid @RequestBody ErpAccountSaveReqVO updateReqVO) {
        accountService.updateAccount(updateReqVO);
        return success(true);
    }

    /**
     * 更新结算账户默认状态
     *
     * @param id            账户 Id
     * @param defaultStatus 默认状态
     * @return 更新结算账户默认状态是否成功
     */
    @PutMapping("/update-default-status")
    @Operation(summary = "更新结算账户默认状态")
    @Parameters({@Parameter(name = "id", description = "账户 Id", required = true), @Parameter(name = "status", description = "状态", required = true)})
    public CommonResult<Boolean> updateAccountDefaultStatus(@RequestParam("id") Long id, @RequestParam("defaultStatus") Boolean defaultStatus) {
        accountService.updateAccountDefaultStatus(id, defaultStatus);
        return success(true);
    }

    /**
     * 删除结算账户
     *
     * @param id 账户 Id
     * @return 删除结算账户是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除结算账户")
    @Parameter(name = "id", description = "账户 Id", required = true)
    @PreAuthorize("@ss.hasPermission('erp:account:delete')")
    public CommonResult<Boolean> deleteAccount(@RequestParam("id") Long id) {
        accountService.deleteAccount(id);
        return success(true);
    }

    /**
     * 获取结算账户
     *
     * @param id 账户 Id
     * @return 结算账户
     */
    @GetMapping("/get")
    @Operation(summary = "获取结算账户")
    @Parameter(name = "id", description = "账户 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:account:query')")
    public CommonResult<ErpAccountRespVO> getAccount(@RequestParam("id") Long id) {
        ErpAccountDO account = accountService.getAccount(id);
        return success(BeanUtils.toBean(account, ErpAccountRespVO.class));
    }

    /**
     * 获取结算账户精简列表
     *
     * @return 结算账户精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取结算账户精简列表", description = "只包含被开启的结算账户，主要用于前端的下拉选项")
    public CommonResult<List<ErpAccountRespVO>> getWarehouseSimpleList() {
        List<ErpAccountDO> list = accountService.getAccountListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(convertList(list, account -> new ErpAccountRespVO().setId(account.getId()).setName(account.getName()).setDefaultStatus(account.getDefaultStatus())));
    }

    /**
     * 获取结算账户分页列表
     *
     * @param pageReqVO 结算账户分页请求
     * @return 结算账户分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取结算账户分页列表")
    @PreAuthorize("@ss.hasPermission('erp:account:query')")
    public CommonResult<PageResult<ErpAccountRespVO>> getAccountPage(@Valid ErpAccountPageReqVO pageReqVO) {
        PageResult<ErpAccountDO> pageResult = accountService.getAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpAccountRespVO.class));
    }

    /**
     * 导出结算账户 Excel
     *
     * @param pageReqVO 结算账户分页请求
     * @param response  导出结算账户响应
     * @throws IOException 导出结算账户异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出结算账户 Excel")
    @PreAuthorize("@ss.hasPermission('erp:account:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAccountExcel(@Valid ErpAccountPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpAccountDO> list = accountService.getAccountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "结算账户.xls", "数据", ErpAccountRespVO.class, BeanUtils.toBean(list, ErpAccountRespVO.class));
    }
}
