package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.UserDO;
import com.frank.cloud.module.system.entity.vo.AuthLoginReqVO;
import com.frank.cloud.module.system.entity.vo.AuthLoginRespVO;
import com.frank.cloud.module.system.entity.vo.AuthSmsLoginReqVO;
import com.frank.cloud.module.system.entity.vo.AuthSocialLoginReqVO;

import javax.validation.Valid;

public interface AuthService {

    /**
     * 账号密码登录
     *
     * @param reqVO 登录请求
     * @return 登录结果
     */
    AuthLoginRespVO login(@Valid AuthLoginReqVO reqVO);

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
    UserDO authenticate(String username, String password);

    /**
     * 刷新访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 登录结果
     */
    AuthLoginRespVO refreshToken(String refreshToken);

    /**
     * 短信登录
     *
     * @param reqVO 短信登录请求
     * @return 登录结果
     */
    AuthLoginRespVO smsLogin(AuthSmsLoginReqVO reqVO);

    /**
     * 社交快捷登录，使用 code 授权码
     *
     * @param reqVO 社交快捷登录请求
     * @return 登录结果
     */
    AuthLoginRespVO socialLogin(@Valid AuthSocialLoginReqVO reqVO);
}
