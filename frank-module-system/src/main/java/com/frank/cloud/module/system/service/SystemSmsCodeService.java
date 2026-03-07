package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.module.api.dto.SmsCodeSendReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeUseReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeValidateReqDTO;

import javax.validation.Valid;

public interface SystemSmsCodeService {

    /**
     * 创建并发送短信验证码
     *
     * @param reqDTO 短信验证码发送请求
     */
    void sendSmsCode(SmsCodeSendReqDTO reqDTO);

    /**
     * 验证并使用短信验证码
     * 如果正确，则将验证码标记成已使用
     * 如果错误，则抛出 {@link ServiceException} 异常
     *
     * @param reqDTO 短信验证码使用请求
     */
    void useSmsCode(@Valid SmsCodeUseReqDTO reqDTO);

    /**
     * 校验验证码是否有效
     *
     * @param reqDTO 短信验证码校验请求
     */
    void validateSmsCode(SmsCodeValidateReqDTO reqDTO);
}
