package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemOAuth2CodeDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.service.SystemAuthService;
import com.frank.cloud.module.system.service.SystemOAuth2CodeService;
import com.frank.cloud.module.system.service.SystemOAuth2GrantService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
public class SystemOAuth2GrantServiceImpl implements SystemOAuth2GrantService {

    @Resource
    private SystemOAuth2TokenService oauth2TokenService;

    @Resource
    private SystemOAuth2CodeService oauth2CodeService;

    @Resource
    private SystemAuthService authService;

    /**
     * 授权码模式，第二阶段，获取 accessToken 访问令牌
     * 对应 Spring Security OAuth2 的 AuthorizationCodeTokenGranter 功能
     *
     * @param clientId    OAuth2 客户端 Id
     * @param code        授权码
     * @param redirectUri 重定向 URI
     * @param state       状态
     * @return 访问令牌
     */
    @Override
    public SystemOAuth2AccessTokenDO grantAuthorizationCodeForAccessToken(String clientId, String code, String redirectUri, String state) {
        SystemOAuth2CodeDO codeDO = oauth2CodeService.consumeAuthorizationCode(code);
        Assert.notNull(codeDO, "授权码不能为空"); // 防御性编程
        // 校验 clientId 是否匹配
        if (!StrUtil.equals(clientId, codeDO.getClientId())) {
            throw exception(ErrorCodeConstants.OAUTH2_GRANT_CLIENT_ID_MISMATCH);
        }
        // 校验 redirectUri 是否匹配
        if (!StrUtil.equals(redirectUri, codeDO.getRedirectUri())) {
            throw exception(ErrorCodeConstants.OAUTH2_GRANT_REDIRECT_URI_MISMATCH);
        }
        // 校验 state 是否匹配
        state = StrUtil.nullToDefault(state, ""); // 数据库 state 为 null 时，会设置为 "" 空串
        if (!StrUtil.equals(state, codeDO.getState())) {
            throw exception(ErrorCodeConstants.OAUTH2_GRANT_STATE_MISMATCH);
        }

        // 创建访问令牌
        return oauth2TokenService.createAccessToken(codeDO.getUserId(), codeDO.getUserType(), codeDO.getClientId(), codeDO.getScopes());
    }

    /**
     * 密码模式
     * 对应 Spring Security OAuth2 的 ResourceOwnerPasswordTokenGranter 功能
     *
     * @param username 用户名
     * @param password 密码
     * @param clientId OAuth2 客户端 Id
     * @param scopes   授权范围
     * @return 访问令牌
     */
    @Override
    public SystemOAuth2AccessTokenDO grantPassword(String username, String password, String clientId, List<String> scopes) {
        // 使用账号 + 密码进行登录
        SystemUserDO user = authService.authenticate(username, password);
        Assert.notNull(user, "用户不能为空！"); // 防御性编程

        // 创建访问令牌
        return oauth2TokenService.createAccessToken(user.getId(), UserTypeEnum.ADMIN.getValue(), clientId, scopes);
    }

    /**
     * 客户端模式
     * 对应 Spring Security OAuth2 的 ClientCredentialsTokenGranter 功能
     *
     * @param clientId OAuth2 客户端 Id
     * @param scopes   授权范围
     * @return 访问令牌
     */
    @Override
    public SystemOAuth2AccessTokenDO grantClientCredentials(String clientId, List<String> scopes) {
        // 项目中使用 OAuth2 解决的是三方应用的授权，内部的 SSO 等问题，所以暂时不考虑 client_credentials 这个场景
        throw new UnsupportedOperationException("暂时不支持 client_credentials 授权模式");
    }

    /**
     * 刷新模式
     * 对应 Spring Security OAuth2 的 ResourceOwnerPasswordTokenGranter 功能
     *
     * @param refreshToken 刷新令牌
     * @param clientId     OAuth2 客户端 Id
     * @return 访问令牌
     */
    @Override
    public SystemOAuth2AccessTokenDO grantRefreshToken(String refreshToken, String clientId) {
        return oauth2TokenService.refreshAccessToken(refreshToken, clientId);
    }

    /**
     * 删除访问令牌
     * 对应 Spring Security OAuth2 的 ConsumerTokenServices 的 revokeToken 方法
     *
     * @param accessToken 访问令牌
     * @param clientId    OAuth2 客户端 Id
     * @return 删除访问令牌是否成功
     */
    @Override
    public Boolean revokeToken(String clientId, String accessToken) {
        // 先查询，保证 clientId 时匹配的
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.getAccessToken(accessToken);
        if (accessTokenDO == null || ObjectUtil.notEqual(clientId, accessTokenDO.getClientId())) {
            return false;
        }
        // 再删除
        return oauth2TokenService.removeAccessToken(accessToken) != null;
    }

    /**
     * 授权码模式，第一阶段，获取 code 授权码
     * 对应 Spring Security OAuth2 的 AuthorizationEndpoint 的 generateCode 方法
     *
     * @param userId      用户 Id
     * @param userType    用户类型
     * @param clientId    OAuth2 客户端 Id
     * @param scopes      授权范围
     * @param redirectUri 重定向 URI
     * @param state       状态
     * @return 授权码
     */
    @Override
    public String grantAuthorizationCodeForCode(Long userId, Integer userType, String clientId, List<String> scopes, String redirectUri, String state) {
        return oauth2CodeService.createAuthorizationCode(userId, userType, clientId, scopes, redirectUri, state).getCode();
    }

    /**
     * 简化模式
     * 对应 Spring Security OAuth2 的 ImplicitTokenGranter 功能
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param clientId OAuth2 客户端 Id
     * @param scopes   授权范围
     * @return 访问令牌
     */
    @Override
    public SystemOAuth2AccessTokenDO grantImplicit(Long userId, Integer userType, String clientId, List<String> scopes) {
        return oauth2TokenService.createAccessToken(userId, userType, clientId, scopes);
    }
}
