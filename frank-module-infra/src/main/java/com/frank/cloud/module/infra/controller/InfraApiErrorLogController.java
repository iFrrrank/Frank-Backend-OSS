package com.frank.cloud.module.infra.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.infra.entity.InfraApiErrorLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiErrorLogPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraApiErrorLogRespVO;
import com.frank.cloud.module.infra.service.InfraApiErrorLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - API 错误日志")
@RestController
@RequestMapping("/infra/api-error-log")
@Validated
public class InfraApiErrorLogController {

    @Resource
    private InfraApiErrorLogService apiErrorLogService;

    /**
     * 更新 API 错误日志的状态
     *
     * @param id            API 错误日志 Id
     * @param processStatus 处理状态
     * @return 更新 API 错误日志的状态是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新 API 错误日志的状态")
    @Parameters({
            @Parameter(name = "id", description = "API 错误日志 Id", required = true, example = "1024"),
            @Parameter(name = "processStatus", description = "处理状态", required = true, example = "1")
    })
    @PreAuthorize("@ss.hasPermission('infra:api-error-log:update-status')")
    public CommonResult<Boolean> updateApiErrorLogProcess(@RequestParam("id") Long id, @RequestParam("processStatus") Integer processStatus) {
        apiErrorLogService.updateApiErrorLogProcess(id, processStatus, getLoginUserId());
        return success(true);
    }

    /**
     * 获取 API 错误日志
     *
     * @param id 错误日志 Id
     * @return API 错误日志
     */
    @GetMapping("/get")
    @Operation(summary = "获取 API 错误日志")
    @Parameter(name = "id", description = "错误日志 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:api-error-log:query')")
    public CommonResult<InfraApiErrorLogRespVO> getApiErrorLog(@RequestParam("id") Long id) {
        InfraApiErrorLogDO apiErrorLog = apiErrorLogService.getApiErrorLog(id);
        return success(BeanUtils.toBean(apiErrorLog, InfraApiErrorLogRespVO.class));
    }

    /**
     * 获取 API 错误日志分页列表
     *
     * @param pageReqVO API 错误日志分页请求
     * @return API 错误日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取 API 错误日志分页列表")
    @PreAuthorize("@ss.hasPermission('infra:api-error-log:query')")
    public CommonResult<PageResult<InfraApiErrorLogRespVO>> getApiErrorLogPage(@Valid InfraApiErrorLogPageReqVO pageReqVO) {
        PageResult<InfraApiErrorLogDO> pageResult = apiErrorLogService.getApiErrorLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InfraApiErrorLogRespVO.class));
    }

    /**
     * 导出 API 错误日志 Excel
     *
     * @param exportReqVO 导出 API 错误日志请求
     * @param response    HttpServletResponse
     * @throws IOException 导出 API 错误日志异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出 API 错误日志 Excel")
    @PreAuthorize("@ss.hasPermission('infra:api-error-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportApiErrorLogExcel(@Valid InfraApiErrorLogPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InfraApiErrorLogDO> list = apiErrorLogService.getApiErrorLogPage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "API 错误日志.xls", "数据", InfraApiErrorLogRespVO.class, BeanUtils.toBean(list, InfraApiErrorLogRespVO.class));
    }
}
