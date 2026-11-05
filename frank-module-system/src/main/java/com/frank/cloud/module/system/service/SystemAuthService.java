package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.AuthSmsSendReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthRegisterReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthResetPasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSmsLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSocialLoginReqVO;

import javax.validation.Valid;

public interface SystemAuthService {

    /**
     * 用户注册
     *
     * @param registerReqVO 用户注册请求
     * @return 注册结果
     */
    SystemAuthLoginRespVO register(@Valid SystemAuthRegisterReqVO registerReqVO);

    /**
     * 账号密码登录
     *
     * @param reqVO 登录请求
     * @return 登录结果
     */
    SystemAuthLoginRespVO login(@Valid SystemAuthLoginReqVO reqVO);

    /**
     * 基于 token 退出登录
     *
     * @param token   token
     * @param logType 登出类型
     */
    void logout(String token, Integer logType);

    /**
     * 验证账号 + 密码。如果通过，则返回用户
     *
     * @param username 账号
     * @param password 密码
     * @return 用户
     */
    SystemUserDO authenticate(String username, String password);

    /**
     * 刷新访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 登录结果
     */
    SystemAuthLoginRespVO refreshToken(String refreshToken);

    /**
     * 短信登录
     *
     * @param reqVO 短信登录请求
     * @return 登录结果
     */
    SystemAuthLoginRespVO smsLogin(SystemAuthSmsLoginReqVO reqVO);

    /**
     * 发送手机验证码
     *
     * @param reqVO 发送手机验证码请求
     */
    void sendSmsCode(AuthSmsSendReqVO reqVO);

    /**
     * 重置密码
     *
     * @param reqVO 重置密码请求
     */
    void resetPassword(SystemAuthResetPasswordReqVO reqVO);

    /**
     * 社交快捷登录，使用 code 授权码
     *
     * @param reqVO 社交快捷登录请求
     * @return 登录结果
     */
    SystemAuthLoginRespVO socialLogin(@Valid SystemAuthSocialLoginReqVO reqVO);
}
