package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.servlet.ServletUtils;
import com.frank.cloud.module.system.framework.sms.core.enums.SystemSmsChannelEnum;
import com.frank.cloud.module.system.service.SystemSmsSendService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/sms/callback")
@Validated
public class SystemSmsCallbackController {

    @Resource
    private SystemSmsSendService smsSendService;

    /**
     * 阿里云短信回调
     *
     * @param request HttpServletRequest
     * @return 阿里云短信回调是否成功
     * @throws Throwable 回调失败，抛出异常
     */
    @PostMapping("/aliyun")
    @PermitAll
    @Operation(summary = "阿里云短信回调", description = "参见 https://help.aliyun.com/zh/sms/developer-reference/configure-delivery-receipts-1 文档")
    public CommonResult<Boolean> receiveAliyunSmsStatus(HttpServletRequest request) throws Throwable {
        String text = ServletUtils.getBody(request);
        smsSendService.receiveSmsStatus(SystemSmsChannelEnum.ALIYUN.getCode(), text);
        return success(true);
    }

    /**
     * 腾讯云短信回调
     *
     * @param request HttpServletRequest
     * @return 腾讯云短信回调是否成功
     * @throws Throwable 回调失败，抛出异常
     */
    @PostMapping("/tencent")
    @PermitAll
    @Operation(summary = "腾讯云短信回调", description = "参见 https://cloud.tencent.com/document/product/382/59178 文档")
    public CommonResult<Boolean> receiveTencentSmsStatus(HttpServletRequest request) throws Throwable {
        String text = ServletUtils.getBody(request);
        smsSendService.receiveSmsStatus(SystemSmsChannelEnum.TENCENT.getCode(), text);
        return success(true);
    }

    /**
     * 华为云短信回调
     *
     * @param request HttpServletRequest
     * @return 华为云短信回调是否成功
     * @throws Throwable 回调失败，抛出异常
     */
    @PostMapping("/huawei")
    @PermitAll
    @Operation(summary = "华为云短信回调", description = "参见 https://support.huaweicloud.com/api-msgsms/sms_05_0003.html 文档")
    public CommonResult<Boolean> receiveHuaweiSmsStatus(HttpServletRequest request) throws Throwable {
        String text = ServletUtils.getBody(request);
        smsSendService.receiveSmsStatus(SystemSmsChannelEnum.HUAWEI.getCode(), text);
        return success(true);
    }
}
