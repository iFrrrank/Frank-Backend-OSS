package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.util.monitor.TracerUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.servlet.ServletUtils;
import com.frank.cloud.framework.common.util.validation.ValidationUtils;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.api.SmsCodeApi;
import com.frank.cloud.module.api.dto.LoginLogCreateReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeSendReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeUseReqDTO;
import com.frank.cloud.module.api.dto.SocialUserBindReqDTO;
import com.frank.cloud.module.api.dto.SocialUserRespDTO;
import com.frank.cloud.module.constants.OAuth2ClientConstants;
import com.frank.cloud.module.enums.LoginLogTypeEnum;
import com.frank.cloud.module.enums.LoginResultEnum;
import com.frank.cloud.module.enums.SmsSceneEnum;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.convert.SystemAuthConvert;
import com.frank.cloud.module.system.entity.vo.AuthSmsSendReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthRegisterReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthResetPasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSmsLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSocialLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemCaptchaVerificationReqVO;
import com.frank.cloud.module.system.service.SystemAuthService;
import com.frank.cloud.module.system.service.SystemLoginLogService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import com.frank.cloud.module.system.service.SystemSocialUserService;
import com.frank.cloud.module.system.service.SystemUserService;
import com.google.common.annotations.VisibleForTesting;
import com.xingyuv.captcha.model.common.ResponseModel;
import com.xingyuv.captcha.model.vo.CaptchaVO;
import com.xingyuv.captcha.service.CaptchaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.servlet.ServletUtils.getClientIP;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_LOGIN_BAD_CREDENTIALS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_LOGIN_CAPTCHA_CODE_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_LOGIN_USER_DISABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_MOBILE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_REGISTER_CAPTCHA_CODE_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUTH_THIRD_LOGIN_NOT_BIND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_MOBILE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;

@Service
@Slf4j
public class SystemAuthServiceImpl implements SystemAuthService {

    @Resource
    private SystemLoginLogService loginLogService;

    @Resource
    private SystemUserService userService;

    @Resource
    private CaptchaService captchaService;

    @Resource
    private SystemSocialUserService socialUserService;

    @Resource
    private SystemOAuth2TokenService oauth2TokenService;

    @Resource
    private SmsCodeApi smsCodeApi;

    @Resource
    private Validator validator;

    /**
     * 验证码的开关，默认为 true
     */
    @Value("${frank.captcha.enable:true}")
    private Boolean captchaEnable;

    /**
     * 用户注册
     *
     * @param registerReqVO 用户注册请求
     * @return 注册结果
     */
    @Override
    public SystemAuthLoginRespVO register(SystemAuthRegisterReqVO registerReqVO) {
        // 1. 校验验证码
        validateCaptcha(registerReqVO);

        // 2. 校验用户名是否已存在
        SystemUserDO user = userService.registerUser(registerReqVO);

        // 3. 创建 Token 令牌，记录登录日志
        return createTokenAfterLoginSuccess(user, registerReqVO.getUsername(), LoginLogTypeEnum.LOGIN_USERNAME);
    }

    /**
     * 账号密码登录
     *
     * @param reqVO 登录请求
     * @return 登录结果
     */
    @Override
    @DataPermission(enable = false)
    public SystemAuthLoginRespVO login(SystemAuthLoginReqVO reqVO) {
        // 校验验证码
        validateCaptcha(reqVO);

        // 使用账号密码，进行登录
        SystemUserDO user = authenticate(reqVO.getUsername(), reqVO.getPassword());

        // 如果 socialType 非空，说明需要绑定社交用户
        if (reqVO.getSocialType() != null) {
            socialUserService.bindSocialUser(new SocialUserBindReqDTO(user.getId(), getUserType().getValue(), reqVO.getSocialType(), reqVO.getSocialCode(), reqVO.getSocialState()));
        }

        // 创建 Token 令牌，记录登录日志
        return createTokenAfterLoginSuccess(user, reqVO.getUsername(), LoginLogTypeEnum.LOGIN_USERNAME);
    }

    /**
     * 基于 token 退出登录
     *
     * @param token   token
     * @param logType 登出类型
     */
    @Override
    public void logout(String token, Integer logType) {
        // 删除访问令牌
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.removeAccessToken(token);
        if (accessTokenDO == null) {
            return;
        }
        // 删除成功，则记录登出日志
        createLogoutLog(accessTokenDO.getUserId(), accessTokenDO.getUserType(), logType);
    }

    /**
     * 验证账号 + 密码。如果通过，则返回用户
     *
     * @param username 账号
     * @param password 密码
     * @return 用户
     */
    @Override
    public SystemUserDO authenticate(String username, String password) {
        final LoginLogTypeEnum logTypeEnum = LoginLogTypeEnum.LOGIN_USERNAME;
        // 校验账号是否存在
        SystemUserDO user = userService.getUserByUsername(username);
        if (user == null) {
            createLoginLog(null, username, logTypeEnum, LoginResultEnum.BAD_CREDENTIALS);
            throw exception(AUTH_LOGIN_BAD_CREDENTIALS);
        }
        if (!userService.isPasswordMatch(password, user.getPassword())) {
            createLoginLog(user.getId(), username, logTypeEnum, LoginResultEnum.BAD_CREDENTIALS);
            throw exception(AUTH_LOGIN_BAD_CREDENTIALS);
        }
        // 校验是否禁用
        if (CommonStatusEnum.isDisable(user.getStatus())) {
            createLoginLog(user.getId(), username, logTypeEnum, LoginResultEnum.USER_DISABLED);
            throw exception(AUTH_LOGIN_USER_DISABLED);
        }
        return user;
    }

    /**
     * 刷新访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 登录结果
     */
    @Override
    public SystemAuthLoginRespVO refreshToken(String refreshToken) {
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.refreshAccessToken(refreshToken, OAuth2ClientConstants.CLIENT_ID_DEFAULT);
        return SystemAuthConvert.INSTANCE.convert(accessTokenDO);
    }

    /**
     * 短信登录
     *
     * @param reqVO 短信登录请求
     * @return 登录结果
     */
    @Override
    public SystemAuthLoginRespVO smsLogin(SystemAuthSmsLoginReqVO reqVO) {
        // 校验验证码
        smsCodeApi.useSmsCode(SystemAuthConvert.INSTANCE.convert(reqVO, SmsSceneEnum.ADMIN_MEMBER_LOGIN.getScene(), getClientIP())).getCheckedData();

        // 获取用户信息
        SystemUserDO user = userService.getUserByMobile(reqVO.getMobile());
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }

        // 创建 Token 令牌，记录登录日志
        return createTokenAfterLoginSuccess(user, reqVO.getMobile(), LoginLogTypeEnum.LOGIN_MOBILE);
    }

    /**
     * 发送手机验证码
     *
     * @param reqVO 发送手机验证码请求
     */
    @Override
    public void sendSmsCode(AuthSmsSendReqVO reqVO) {
        // 如果是重置密码场景，需要校验图形验证码是否正确
        if (Objects.equals(SmsSceneEnum.ADMIN_MEMBER_RESET_PASSWORD.getScene(), reqVO.getScene())) {
            ResponseModel response = doValidateCaptcha(reqVO);
            if (!response.isSuccess()) {
                throw exception(AUTH_REGISTER_CAPTCHA_CODE_ERROR, response.getRepMsg());
            }
        }

        // 登录场景，验证是否存在
        if (userService.getUserByMobile(reqVO.getMobile()) == null) {
            throw exception(AUTH_MOBILE_NOT_EXISTS);
        }
        // 发送验证码
        SmsCodeSendReqDTO sendReqDTO = new SmsCodeSendReqDTO();
        sendReqDTO.setMobile(reqVO.getMobile());
        sendReqDTO.setScene(reqVO.getScene());
        sendReqDTO.setCreateIp(getClientIP());
        smsCodeApi.sendSmsCode(sendReqDTO).getCheckedData();
    }

    /**
     * 重置密码
     *
     * @param reqVO 重置密码请求
     */
    @Override
    public void resetPassword(SystemAuthResetPasswordReqVO reqVO) {
        SystemUserDO userByMobile = userService.getUserByMobile(reqVO.getMobile());
        if (userByMobile == null) {
            throw exception(USER_MOBILE_NOT_EXISTS);
        }

        SmsCodeUseReqDTO useReqDTO = new SmsCodeUseReqDTO();
        useReqDTO.setCode(reqVO.getCode());
        useReqDTO.setMobile(reqVO.getMobile());
        useReqDTO.setScene(SmsSceneEnum.ADMIN_MEMBER_RESET_PASSWORD.getScene());
        useReqDTO.setUsedIp(getClientIP());
        smsCodeApi.useSmsCode(useReqDTO).getCheckedData();

        userService.updateUserPassword(userByMobile.getId(), reqVO.getPassword());
    }

    /**
     * 社交快捷登录，使用 code 授权码
     *
     * @param reqVO 社交快捷登录请求
     * @return 登录结果
     */
    @Override
    public SystemAuthLoginRespVO socialLogin(SystemAuthSocialLoginReqVO reqVO) {
        // 使用 code 授权码，进行登录。然后，获取到绑定的用户 Id
        SocialUserRespDTO socialUser = socialUserService.getSocialUserByCode(UserTypeEnum.ADMIN.getValue(), reqVO.getType(), reqVO.getCode(), reqVO.getState());
        if (socialUser == null || socialUser.getUserId() == null) {
            throw exception(AUTH_THIRD_LOGIN_NOT_BIND);
        }

        // 获取用户
        SystemUserDO user = userService.getUser(socialUser.getUserId());
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }

        // 创建 Token 令牌，记录登录日志
        return createTokenAfterLoginSuccess(user, user.getUsername(), LoginLogTypeEnum.LOGIN_SOCIAL);
    }

    /**
     * 登录时校验验证码
     *
     * @param reqVO 登录请求
     */
    @VisibleForTesting
    void validateCaptcha(SystemAuthLoginReqVO reqVO) {
        ResponseModel response = doValidateCaptcha(reqVO);
        // 校验验证码
        if (!response.isSuccess()) {
            // 创建登录失败日志（验证码不正确)
            createLoginLog(null, reqVO.getUsername(), LoginLogTypeEnum.LOGIN_USERNAME, LoginResultEnum.CAPTCHA_CODE_ERROR);
            throw exception(AUTH_LOGIN_CAPTCHA_CODE_ERROR, response.getRepMsg());
        }
    }

    /**
     * 注册时校验验证码
     *
     * @param reqVO 注册请求
     */
    @VisibleForTesting
    void validateCaptcha(SystemAuthRegisterReqVO reqVO) {
        ResponseModel response = doValidateCaptcha(reqVO);
        // 验证不通过
        if (!response.isSuccess()) {
            throw exception(AUTH_REGISTER_CAPTCHA_CODE_ERROR, response.getRepMsg());
        }
    }

    /**
     * 校验验证码
     *
     * @param reqVO 验证码请求
     * @return 验证结果
     */
    private ResponseModel doValidateCaptcha(SystemCaptchaVerificationReqVO reqVO) {
        // 如果验证码关闭，则不进行校验
        if (!captchaEnable) {
            return ResponseModel.success();
        }
        ValidationUtils.validate(validator, reqVO, SystemCaptchaVerificationReqVO.CodeEnableGroup.class);
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCaptchaVerification(reqVO.getCaptchaVerification());
        return captchaService.verification(captchaVO);
    }

    /**
     * 校验用户状态
     *
     * @param user     用户
     * @param username 用户名
     * @param logType  登录类型
     */
    private void validateUserStatus(SystemUserDO user, String username, LoginLogTypeEnum logType) {
        if (CommonStatusEnum.isDisable(user.getStatus())) {
            createLoginLog(user.getId(), username, logType, LoginResultEnum.USER_DISABLED);
            throw exception(AUTH_LOGIN_USER_DISABLED);
        }
    }

    /**
     * 插入登陆日志
     *
     * @param userId      用户 Id
     * @param username    用户名
     * @param logTypeEnum 登录类型
     * @param loginResult 登录结果
     */
    private void createLoginLog(Long userId, String username, LoginLogTypeEnum logTypeEnum, LoginResultEnum loginResult) {
        // 插入登录日志
        LoginLogCreateReqDTO reqDTO = new LoginLogCreateReqDTO();
        reqDTO.setLogType(logTypeEnum.getType());
        reqDTO.setTraceId(TracerUtils.getTraceId());
        reqDTO.setUserId(userId);
        reqDTO.setUserType(getUserType().getValue());
        reqDTO.setUsername(username);
        reqDTO.setUserAgent(ServletUtils.getUserAgent());
        reqDTO.setUserIp(getClientIP());
        reqDTO.setResult(loginResult.getResult());
        loginLogService.createLoginLog(reqDTO);
        // 更新最后登录时间
        if (userId != null && Objects.equals(LoginResultEnum.SUCCESS.getResult(), loginResult.getResult())) {
            userService.updateUserLogin(userId, getClientIP());
        }
    }

    /**
     * 获取用户类型
     *
     * @return 用户类型
     */
    private UserTypeEnum getUserType() {
        return UserTypeEnum.ADMIN;
    }

    /**
     * 创建 Token 令牌，记录登录日志
     *
     * @param user     用户
     * @param username 用户名
     * @param logType  登录类型
     * @return 登录结果
     */
    private SystemAuthLoginRespVO createTokenAfterLoginSuccess(SystemUserDO user, String username, LoginLogTypeEnum logType) {
        // 统一校验用户状态，避免短信、社交等登录方式遗漏
        validateUserStatus(user, username, logType);

        // 插入登陆日志
        createLoginLog(user.getId(), username, logType, LoginResultEnum.SUCCESS);
        // 创建访问令牌
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.createAccessToken(user.getId(), getUserType().getValue(),
                OAuth2ClientConstants.CLIENT_ID_DEFAULT, null);
        // 构建返回结果
        return BeanUtils.toBean(accessTokenDO, SystemAuthLoginRespVO.class);
    }

    /**
     * 记录登出日志
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param logType  登出类型
     */
    private void createLogoutLog(Long userId, Integer userType, Integer logType) {
        LoginLogCreateReqDTO reqDTO = new LoginLogCreateReqDTO();
        reqDTO.setLogType(logType);
        reqDTO.setTraceId(TracerUtils.getTraceId());
        reqDTO.setUserId(userId);
        reqDTO.setUserType(userType);
        if (ObjectUtil.equal(getUserType().getValue(), userType)) {
            reqDTO.setUsername(getUsername(userId));
        }
        // else {
        // SystemTODO 会员
        // reqDTO.setUsername(memberService.getMemberUserMobile(userId));
        // }
        reqDTO.setUserAgent(ServletUtils.getUserAgent());
        reqDTO.setUserIp(getClientIP());
        reqDTO.setResult(LoginResultEnum.SUCCESS.getResult());
        loginLogService.createLoginLog(reqDTO);
    }

    /**
     * 获取用户名
     *
     * @param userId 用户 Id
     * @return 用户名
     */
    private String getUsername(Long userId) {
        if (userId == null) {
            return null;
        }
        SystemUserDO user = userService.getUser(userId);
        return user != null ? user.getUsername() : null;
    }
}
