package com.frank.cloud.module.system.controller;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.util.servlet.ServletUtils;
import com.xingyuv.captcha.model.common.ResponseModel;
import com.xingyuv.captcha.model.vo.CaptchaVO;
import com.xingyuv.captcha.service.CaptchaService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;

@RestController("adminCaptchaController")
@RequestMapping("/system/captcha")
public class SystemCaptchaController {

    @Resource
    private CaptchaService captchaService;

    /**
     * 生成唯一标识，用于标识客户端请求的来源
     *
     * @param request HttpServletRequest
     * @return 客户端请求唯一标识
     */
    public static String getRemoteId(HttpServletRequest request) {
        String ip = ServletUtils.getClientIP(request);
        String ua = request.getHeader("user-agent");
        if (StrUtil.isNotBlank(ip)) {
            return ip + ua;
        }
        return request.getRemoteAddr() + ua;
    }

    /**
     * 获取验证码
     *
     * @param data    获取验证码请求
     * @param request HttpServletRequest
     * @return 验证码
     */
    @PostMapping({"/get"})
    @Operation(summary = "获取验证码")
    @PermitAll
    public ResponseModel get(@RequestBody CaptchaVO data, HttpServletRequest request) {
        assert request.getRemoteHost() != null;
        data.setBrowserInfo(getRemoteId(request));
        return captchaService.get(data);
    }

    /**
     * 校验验证码
     *
     * @param data    获取验证码请求
     * @param request HttpServletRequest
     * @return 校验验证码结果
     */
    @PostMapping("/check")
    @Operation(summary = "校验验证码")
    @PermitAll
    public ResponseModel check(@RequestBody CaptchaVO data, HttpServletRequest request) {
        data.setBrowserInfo(getRemoteId(request));
        return captchaService.check(data);
    }
}
