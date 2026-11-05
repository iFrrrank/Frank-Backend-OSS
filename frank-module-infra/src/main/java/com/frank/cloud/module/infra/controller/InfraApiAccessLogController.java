package com.frank.cloud.module.infra.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.infra.entity.InfraApiAccessLogDO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraApiAccessLogRespVO;
import com.frank.cloud.module.infra.service.InfraApiAccessLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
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

@Tag(name = "管理后台 - API 访问日志")
@RestController
@RequestMapping("/infra/api-access-log")
@Validated
public class InfraApiAccessLogController {

    @Resource
    private InfraApiAccessLogService apiAccessLogService;

    /**
     * 获取 API 访问日志
     *
     * @param id 访问日志 Id
     * @return API 访问日志
     */
    @GetMapping("/get")
    @Operation(summary = "获取 API 访问日志")
    @Parameter(name = "id", description = "访问日志 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:api-access-log:query')")
    public CommonResult<InfraApiAccessLogRespVO> getApiAccessLog(@RequestParam("id") Long id) {
        InfraApiAccessLogDO apiAccessLog = apiAccessLogService.getApiAccessLog(id);
        return success(BeanUtils.toBean(apiAccessLog, InfraApiAccessLogRespVO.class));
    }

    /**
     * 获取 API 访问日志分页列表
     *
     * @param pageReqVO API 访问日志分页请求
     * @return API 访问日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取 API 访问日志分页列表")
    @PreAuthorize("@ss.hasPermission('infra:api-access-log:query')")
    public CommonResult<PageResult<InfraApiAccessLogRespVO>> getApiAccessLogPage(@Valid InfraApiAccessLogPageReqVO pageReqVO) {
        PageResult<InfraApiAccessLogDO> pageResult = apiAccessLogService.getApiAccessLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InfraApiAccessLogRespVO.class));
    }

    /**
     * 导出 API 访问日志 Excel
     *
     * @param exportReqVO 导出 API 访问日志请求
     * @param response    HttpServletResponse
     * @throws IOException 导出 API 访问日志异常 IOException
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出 API 访问日志 Excel")
    @PreAuthorize("@ss.hasPermission('infra:api-access-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportApiAccessLogExcel(@Valid InfraApiAccessLogPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InfraApiAccessLogDO> list = apiAccessLogService.getApiAccessLogPage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "API 访问日志.xls", "数据", InfraApiAccessLogRespVO.class, BeanUtils.toBean(list, InfraApiAccessLogRespVO.class));
    }
}
