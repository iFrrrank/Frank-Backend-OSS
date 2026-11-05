package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.framework.translate.core.TranslateUtils;
import com.frank.cloud.module.system.entity.SystemOperateLogDO;
import com.frank.cloud.module.system.entity.vo.SystemOperateLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemOperateLogRespVO;
import com.frank.cloud.module.system.service.SystemOperateLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

@RestController
@RequestMapping("/system/operate-log")
@Validated
public class SystemOperateLogController {

    @Resource
    private SystemOperateLogService operateLogService;

    /**
     * 获取操作日志
     *
     * @param id 操作日志 Id
     * @return 操作日志
     */
    @GetMapping("/get")
    @Operation(summary = "查看操作日志")
    @Parameter(name = "id", description = "操作日志 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:operate-log:query')")
    public CommonResult<SystemOperateLogRespVO> getOperateLog(@RequestParam("id") Long id) {
        SystemOperateLogDO operateLog = operateLogService.getOperateLog(id);
        return success(BeanUtils.toBean(operateLog, SystemOperateLogRespVO.class));
    }

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 操作日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取操作日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:operate-log:query')")
    public CommonResult<PageResult<SystemOperateLogRespVO>> pageOperateLog(@Valid SystemOperateLogPageReqVO pageReqVO) {
        PageResult<SystemOperateLogDO> pageResult = operateLogService.getOperateLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemOperateLogRespVO.class));
    }

    /**
     * 导出操作日志
     *
     * @param response    HttpServletResponse
     * @param exportReqVO 操作日志分页列表
     * @throws IOException IOException
     */
    @Operation(summary = "导出操作日志")
    @GetMapping({"/export-excel", "/export"})
    @PreAuthorize("@ss.hasPermission('system:operate-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOperateLog(HttpServletResponse response, @Valid SystemOperateLogPageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemOperateLogDO> list = operateLogService.getOperateLogPage(exportReqVO).getList();
        ExcelUtils.write(response, "操作日志.xls", "数据列表", SystemOperateLogRespVO.class, TranslateUtils.translate(BeanUtils.toBean(list, SystemOperateLogRespVO.class)));
    }
}
