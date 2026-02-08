package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemMailLogDO;
import com.frank.cloud.module.system.entity.vo.SystemMailLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailLogRespVO;
import com.frank.cloud.module.system.service.SystemMailLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/mail-log")
@Validated
public class SystemMailLogController {

    @Resource
    private SystemMailLogService mailLogService;

    /**
     * 获取邮箱日志分页列表
     *
     * @param pageVO 分页请求
     * @return 邮箱日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取邮箱日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:mail-log:query')")
    public CommonResult<PageResult<SystemMailLogRespVO>> getMailLogPage(@Valid SystemMailLogPageReqVO pageVO) {
        PageResult<SystemMailLogDO> pageResult = mailLogService.getMailLogPage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemMailLogRespVO.class));
    }

    /**
     * 获取邮箱日志
     *
     * @param id 邮箱日志 Id
     * @return 邮箱日志
     */
    @GetMapping("/get")
    @Operation(summary = "获取邮箱日志")
    @Parameter(name = "id", description = "邮箱日志 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:mail-log:query')")
    public CommonResult<SystemMailLogRespVO> getMailLog(@RequestParam("id") Long id) {
        SystemMailLogDO log = mailLogService.getMailLog(id);
        return success(BeanUtils.toBean(log, SystemMailLogRespVO.class));
    }
}
