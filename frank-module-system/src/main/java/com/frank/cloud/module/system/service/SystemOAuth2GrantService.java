package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;

import java.util.List;

/**
 * OAuth2 授予 Service 接口
 * 从功能上，和 Spring Security OAuth 的 TokenGranter 的功能，提供访问令牌、刷新令牌的操作
 * 将自身的 AdminUser 用户，授权给第三方应用，采用 OAuth2.0 的协议。
 * 为什么自身也作为一个第三方应用，也走这套流程呢？
 * 当然可以这么做，采用 password 模式。考虑到大多数开发者使用不到这个特性，OAuth2.0 毕竟有一定学习成本，所以暂时没有采取这种方式。
 */
public interface SystemOAuth2GrantService {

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
    SystemOAuth2AccessTokenDO grantAuthorizationCodeForAccessToken(String clientId, String code, String redirectUri, String state);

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
    SystemOAuth2AccessTokenDO grantPassword(String username, String password, String clientId, List<String> scopes);

    /**
     * 客户端模式
     * 对应 Spring Security OAuth2 的 ClientCredentialsTokenGranter 功能
     *
     * @param clientId OAuth2 客户端 Id
     * @param scopes   授权范围
     * @return 访问令牌
     */
    SystemOAuth2AccessTokenDO grantClientCredentials(String clientId, List<String> scopes);

    /**
     * 刷新模式
     * 对应 Spring Security OAuth2 的 ResourceOwnerPasswordTokenGranter 功能
     *
     * @param refreshToken 刷新令牌
     * @param clientId     OAuth2 客户端 Id
     * @return 访问令牌
     */
    SystemOAuth2AccessTokenDO grantRefreshToken(String refreshToken, String clientId);

    /**
     * 删除访问令牌
     * 对应 Spring Security OAuth2 的 ConsumerTokenServices 的 revokeToken 方法
     *
     * @param accessToken 访问令牌
     * @param clientId    OAuth2 客户端 Id
     * @return 删除访问令牌是否成功
     */
    Boolean revokeToken(String clientId, String accessToken);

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
    String grantAuthorizationCodeForCode(Long userId, Integer userType, String clientId, List<String> scopes, String redirectUri, String state);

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
    SystemOAuth2AccessTokenDO grantImplicit(Long userId, Integer userType, String clientId, List<String> scopes);
}
