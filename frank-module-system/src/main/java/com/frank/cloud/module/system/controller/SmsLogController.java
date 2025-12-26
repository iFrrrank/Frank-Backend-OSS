package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SmsLogDO;
import com.frank.cloud.module.system.entity.vo.SmsLogPageReqVO;
import com.frank.cloud.module.system.entity.vo.SmsLogRespVO;
import com.frank.cloud.module.system.service.SmsLogService;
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
@RequestMapping("/system/sms-log")
@Validated
public class SmsLogController {

    @Resource
    private SmsLogService smsLogService;

    /**
     * 获取短信日志分页列表
     *
     * @param pageReqVO 短信日志分页请求
     * @return 短信日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取短信日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:sms-log:query')")
    public CommonResult<PageResult<SmsLogRespVO>> getSmsLogPage(@Valid SmsLogPageReqVO pageReqVO) {
        PageResult<SmsLogDO> pageResult = smsLogService.getSmsLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SmsLogRespVO.class));
    }
}
