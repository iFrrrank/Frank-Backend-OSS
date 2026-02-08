package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemSmsLogDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsLogRespVO;
import com.frank.cloud.module.system.service.SystemSmsLogService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/sms-log")
@Validated
public class SystemSmsLogController {

    @Resource
    private SystemSmsLogService smsLogService;

    /**
     * 获取短信日志分页列表
     *
     * @param pageReqVO 短信日志分页请求
     * @return 短信日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取短信日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:sms-log:query')")
    public CommonResult<PageResult<SystemSmsLogRespVO>> getSmsLogPage(@Valid SystemSmsLogPageReqVO pageReqVO) {
        PageResult<SystemSmsLogDO> pageResult = smsLogService.getSmsLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemSmsLogRespVO.class));
    }

    /**
     * 导出短信日志
     *
     * @param exportReqVO 导出短信日志请求
     * @param response    HttpServletResponse
     * @throws IOException 导出失败，抛出异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出短信日志")
    @PreAuthorize("@ss.hasPermission('system:sms-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSmsLogExcel(@Valid SystemSmsLogPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemSmsLogDO> list = smsLogService.getSmsLogPage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "短信日志.xls", "数据", SystemSmsLogRespVO.class, BeanUtils.toBean(list, SystemSmsLogRespVO.class));
    }
}
