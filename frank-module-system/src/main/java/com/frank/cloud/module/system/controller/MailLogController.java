package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.MailLogDO;
import com.frank.cloud.module.system.entity.vo.MailLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.MailLogRespVO;
import com.frank.cloud.module.system.service.MailLogService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/mail-log")
@Validated
public class MailLogController {

    @Resource
    private MailLogService mailLogService;

    /**
     * 获取邮箱日志分页列表
     *
     * @param pageVO 分页请求
     * @return 邮箱日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取邮箱日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:mail-log:query')")
    public CommonResult<PageResult<MailLogRespVO>> getMailLogPage(@Valid MailLogPageReqVO pageVO) {
        PageResult<MailLogDO> pageResult = mailLogService.getMailLogPage(pageVO);
        return success(BeanUtils.toBean(pageResult, MailLogRespVO.class));
    }
}
