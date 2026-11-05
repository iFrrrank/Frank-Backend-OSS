package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemLoginLogDO;
import com.frank.cloud.module.system.entity.vo.SystemLoginLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemLoginLogRespVO;
import com.frank.cloud.module.system.service.SystemLoginLogService;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/system/login-log")
@Validated
public class SystemLoginLogController {

    @Resource
    private SystemLoginLogService loginLogService;

    /**
     * 获取登录日志
     *
     * @param id 登录日志 Id
     * @return 登录日志
     */
    @GetMapping("/get")
    @Operation(summary = "获取登录日志")
    @PreAuthorize("@ss.hasPermission('system:login-log:query')")
    public CommonResult<SystemLoginLogRespVO> getLoginLog(@RequestParam("id") Long id) {
        SystemLoginLogDO loginLog = loginLogService.getLoginLog(id);
        return success(BeanUtils.toBean(loginLog, SystemLoginLogRespVO.class));
    }

    /**
     * 获取登录日志分页列表
     *
     * @param pageReqVO 分页请求
     * @return 登录日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取登录日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:login-log:query')")
    public CommonResult<PageResult<SystemLoginLogRespVO>> getLoginLogPage(@Valid SystemLoginLogPageReqVO pageReqVO) {
        PageResult<SystemLoginLogDO> pageResult = loginLogService.getLoginLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemLoginLogRespVO.class));
    }

    /**
     * 导出登录日志
     *
     * @param response    HttpServletResponse
     * @param exportReqVO 登录日志分页列表
     * @throws IOException IOException
     */
    @GetMapping({"/export-excel", "/export"})
    @Operation(summary = "导出登录日志")
    @PreAuthorize("@ss.hasPermission('system:login-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLoginLog(HttpServletResponse response, @Valid SystemLoginLogPageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemLoginLogDO> list = loginLogService.getLoginLogPage(exportReqVO).getList();
        // 输出
        ExcelUtils.write(response, "登录日志.xls", "数据列表", SystemLoginLogRespVO.class, BeanUtils.toBean(list, SystemLoginLogRespVO.class));
    }
}
