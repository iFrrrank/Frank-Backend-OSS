package com.frank.cloud.module.system.controller;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.enums.OAuth2GrantTypeEnum;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ApproveDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.convert.SystemOAuth2OpenConvert;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenAccessTokenRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenAuthorizeInfoRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenCheckTokenRespVO;
import com.frank.cloud.module.system.service.SystemOAuth2ApproveService;
import com.frank.cloud.module.system.service.SystemOAuth2ClientService;
import com.frank.cloud.module.system.service.SystemOAuth2GrantService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import com.frank.cloud.module.system.utils.OAuth2Utils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.enums.GlobalErrorCodeConstants.BAD_REQUEST;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception0;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.http.HttpUtils.obtainBasicAuthorization;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * 提供给外部应用调用为主
 * 一般来说，管理后台的 /system-api/* 是不直接提供给外部应用使用，主要是外部应用能够访问的数据与接口是有限的，而管理后台的 RBAC 无法很好的控制。
 * 参考大量的开放平台，都是独立的一套 OpenAPI，对应到【本系统】就是在 Controller 下新建 open 包，实现 /open-api/* 接口，然后通过 scope 进行控制。
 * 另外，一个公司如果有多个管理后台，它们 client_id 产生的 access token 相互之间是无法互通的，即无法访问它们系统的 API 接口，直到两个 client_id 产生信任授权。
 * 考虑到【本系统】暂时不想做的过于复杂，默认只有获取到 access token 之后，可以访问【本系统】管理后台的 /system-api/* 所有接口，除非手动添加 scope 控制。
 * scope 的使用示例，可见 {@link SystemOAuth2UserController} 类
 */
@RestController
@RequestMapping("/system/oauth2")
@Validated
@Slf4j
public class SystemOAuth2OpenController {

    @Resource
    private SystemOAuth2GrantService oauth2GrantService;

    @Resource
    private SystemOAuth2ClientService oauth2ClientService;

    @Resource
    private SystemOAuth2TokenService oauth2TokenService;

    @Resource
    private SystemOAuth2ApproveService oauth2ApproveService;

    /**
     * 授权类型枚举
     *
     * @param responseType 响应类型
     * @return 授权类型枚举
     */
    private static OAuth2GrantTypeEnum getGrantTypeEnum(String responseType) {
        if (StrUtil.equals(responseType, "code")) {
            return OAuth2GrantTypeEnum.AUTHORIZATION_CODE;
        }
        if (StrUtil.equalsAny(responseType, "token")) {
            return OAuth2GrantTypeEnum.IMPLICIT;
        }
        throw exception0(BAD_REQUEST.getCode(), "response_type 参数值只允许 code 和 token");
    }

    /**
     * 获取访问令牌
     * 对应 Spring Security OAuth 的 TokenEndpoint 类的 postAccessToken 方法
     * 授权码 authorization_code 模式时：code + redirectUri + state 参数
     * 密码 password 模式时：username + password + scope 参数
     * 刷新 refresh_token 模式时：refreshToken 参数
     * 客户端 client_credentials 模式：scope 参数
     * 简化 implicit 模式时：不支持
     * 注意，默认需要传递 client_id + client_secret 参数
     *
     * @param request      HttpServletRequest
     * @param grantType    授权类型
     * @param code         授权编码
     * @param redirectUri  重定向 URI
     * @param state        状态
     * @param username     用户名
     * @param password     密码
     * @param scope        授权范围
     * @param refreshToken 刷新令牌
     * @return 访问令牌
     */
    @PostMapping("/token")
    @PermitAll
    @Operation(summary = "获取访问令牌", description = "适合 code 授权码模式，或者 implicit 简化模式；在 sso.vue 单点登录界面被【获取】调用")
    @Parameters({
            @Parameter(name = "grant_type", required = true, description = "授权类型", example = "code"),
            @Parameter(name = "code", description = "授权范围", example = "userinfo.read"),
            @Parameter(name = "redirect_uri", description = "重定向 URI", example = "https://www.frank.tech.cn"),
            @Parameter(name = "state", description = "状态", example = "1"),
            @Parameter(name = "username", example = "frank"),
            @Parameter(name = "password", example = "********"), // 多个使用空格分隔
            @Parameter(name = "scope", example = "user_info"),
            @Parameter(name = "refresh_token", example = "123424233"),
    })
    public CommonResult<SystemOAuth2OpenAccessTokenRespVO> postAccessToken(HttpServletRequest request,
                                                                           @RequestParam("grant_type") String grantType,
                                                                           @RequestParam(value = "code", required = false) String code, // 授权码模式
                                                                           @RequestParam(value = "redirect_uri", required = false) String redirectUri, // 授权码模式
                                                                           @RequestParam(value = "state", required = false) String state, // 授权码模式
                                                                           @RequestParam(value = "username", required = false) String username, // 密码模式
                                                                           @RequestParam(value = "password", required = false) String password, // 密码模式
                                                                           @RequestParam(value = "scope", required = false) String scope, // 密码模式
                                                                           @RequestParam(value = "refresh_token", required = false) String refreshToken) { // 刷新模式
        List<String> scopes = OAuth2Utils.buildScopes(scope);
        // 1.1 校验授权类型
        OAuth2GrantTypeEnum grantTypeEnum = OAuth2GrantTypeEnum.getByGrantType(grantType);
        if (grantTypeEnum == null) {
            throw exception0(BAD_REQUEST.getCode(), StrUtil.format("未知授权类型({})", grantType));
        }
        if (grantTypeEnum == OAuth2GrantTypeEnum.IMPLICIT) {
            throw exception0(BAD_REQUEST.getCode(), "Token 接口不支持 implicit 授权模式");
        }

        // 1.2 校验客户端
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        if (clientIdAndSecret == null) {
            throw exception0(BAD_REQUEST.getCode(), "客户端认证失败");
        }
        SystemOAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1], grantType, scopes, redirectUri);

        // 2. 根据授权模式，获取访问令牌
        SystemOAuth2AccessTokenDO accessTokenDO;
        switch (grantTypeEnum) {
            case AUTHORIZATION_CODE:
                accessTokenDO = oauth2GrantService.grantAuthorizationCodeForAccessToken(client.getClientId(), code, redirectUri, state);
                break;
            case PASSWORD:
                accessTokenDO = oauth2GrantService.grantPassword(username, password, client.getClientId(), scopes);
                break;
            case CLIENT_CREDENTIALS:
                accessTokenDO = oauth2GrantService.grantClientCredentials(client.getClientId(), scopes);
                break;
            case REFRESH_TOKEN:
                accessTokenDO = oauth2GrantService.grantRefreshToken(refreshToken, client.getClientId());
                break;
            default:
                throw new IllegalArgumentException("未知授权类型：" + grantType);
        }
        Assert.notNull(accessTokenDO, "访问令牌不能为空"); // 防御性检查
        return success(SystemOAuth2OpenConvert.INSTANCE.convert(accessTokenDO));
    }

    /**
     * 删除访问令牌
     *
     * @param request HttpServletRequest
     * @param token   访问令牌
     * @return 删除访问令牌是否成功
     */
    @DeleteMapping("/token")
    @PermitAll
    @Operation(summary = "删除访问令牌")
    @Parameter(name = "token", required = true, description = "访问令牌", example = "biu")
    public CommonResult<Boolean> revokeToken(HttpServletRequest request, @RequestParam("token") String token) {
        // 校验客户端
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        if (clientIdAndSecret == null) {
            throw exception0(BAD_REQUEST.getCode(), "客户端认证失败");
        }
        SystemOAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1], null, null, null);
        // 删除访问令牌
        return success(oauth2GrantService.revokeToken(client.getClientId(), token));
    }

    /**
     * 校验访问令牌
     * 对应 Spring Security OAuth 的 CheckTokenEndpoint 类的 checkToken 方法
     *
     * @param request HttpServletRequest
     * @param token   访问令牌
     * @return 校验访问令牌结果
     */
    @PostMapping("/check-token")
    @PermitAll
    @Operation(summary = "校验访问令牌")
    @Parameter(name = "token", required = true, description = "访问令牌", example = "biu")
    public CommonResult<SystemOAuth2OpenCheckTokenRespVO> checkToken(HttpServletRequest request, @RequestParam("token") String token) {
        // 校验客户端
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        if (clientIdAndSecret == null) {
            throw exception0(BAD_REQUEST.getCode(), "客户端认证失败");
        }
        oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1], null, null, null);
        // 校验令牌
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2TokenService.checkAccessToken(token);
        Assert.notNull(accessTokenDO, "访问令牌不能为空"); // 防御性检查
        return success(SystemOAuth2OpenConvert.INSTANCE.convert2(accessTokenDO));
    }

    /**
     * 获取授权信息
     * 对应 Spring Security OAuth 的 AuthorizationEndpoint 类的 authorize 方法
     *
     * @param clientId OAuth2 客户端 Id
     * @return 授权信息
     */
    @GetMapping("/authorize")
    @Operation(summary = "获取授权信息", description = "适合 code 授权码模式，或者 implicit 简化模式；在 sso.vue 单点登录界面被【获取】调用")
    @Parameter(name = "clientId", required = true, description = "客户端编号", example = "1024")
    public CommonResult<SystemOAuth2OpenAuthorizeInfoRespVO> authorize(@RequestParam("clientId") String clientId) {
        // 0. 校验用户已经登录。通过 Spring Security 实现

        // 1. 获取 Client 客户端的信息
        SystemOAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientId);
        // 2. 获取用户已经授权的信息
        List<SystemOAuth2ApproveDO> approves = oauth2ApproveService.getApproveList(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), clientId);
        // 拼接返回
        return success(SystemOAuth2OpenConvert.INSTANCE.convert(client, approves));
    }

    /**
     * 申请授权
     * 对应 Spring Security OAuth 的 AuthorizationEndpoint 类的 approveOrDeny 方法
     * 场景一：【自动授权 autoApprove = true】
     * 刚进入 sso.vue 界面，调用该接口，用户历史已经给该应用做过对应的授权，或者 OAuth2Client 支持该 scope 的自动授权
     * 场景二：【手动授权 autoApprove = false】
     * 在 sso.vue 界面，用户选择好 scope 授权范围，调用该接口，进行授权。此时，approved 为 true 或者 false
     * 因为前后端分离，Axios 无法很好的处理 302 重定向，所以和 Spring Security OAuth 略有不同，返回结果是重定向的 URL，剩余交给前端处理
     *
     * @param responseType 响应类型
     * @param clientId     OAuth2 客户端 Id
     * @param scope        授权范围
     * @param redirectUri  重定向 URI
     * @param autoApprove  用户是否接受
     * @param state        状态
     * @return 授权结果
     */
    @PostMapping("/authorize")
    @Operation(summary = "申请授权", description = "适合 code 授权码模式，或者 implicit 简化模式；在 sso.vue 单点登录界面被【提交】调用")
    @Parameters({
            @Parameter(name = "response_type", required = true, description = "响应类型", example = "code"),
            @Parameter(name = "client_id", required = true, description = "客户端编号", example = "1024"),
            @Parameter(name = "scope", description = "授权范围", example = "userinfo.read"), // 使用 Map<String, Boolean> 格式，Spring MVC 暂时不支持这么接收参数
            @Parameter(name = "redirect_uri", required = true, description = "重定向 URI", example = "https://www.frank.tech.cn"),
            @Parameter(name = "auto_approve", required = true, description = "用户是否接受", example = "true"),
            @Parameter(name = "state", example = "1")
    })
    public CommonResult<String> approveOrDeny(@RequestParam("response_type") String responseType,
                                              @RequestParam("client_id") String clientId,
                                              @RequestParam(value = "scope", required = false) String scope,
                                              @RequestParam("redirect_uri") String redirectUri,
                                              @RequestParam(value = "auto_approve") Boolean autoApprove,
                                              @RequestParam(value = "state", required = false) String state) {
        @SuppressWarnings("unchecked")
        Map<String, Boolean> scopes = JsonUtils.parseObject(scope, Map.class);
        scopes = ObjectUtil.defaultIfNull(scopes, Collections.emptyMap());
        // 0. 校验用户已经登录。通过 Spring Security 实现

        // 1.1 校验 responseType 是否满足 code 或者 token 值
        OAuth2GrantTypeEnum grantTypeEnum = getGrantTypeEnum(responseType);
        // 1.2 校验 redirectUri 重定向域名是否合法 + 校验 scope 是否在 Client 授权范围内
        SystemOAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientId, null,
                grantTypeEnum.getGrantType(), scopes.keySet(), redirectUri);

        // 2.1 假设 approved 为 null，说明是场景一
        if (Boolean.TRUE.equals(autoApprove)) {
            // 如果无法自动授权通过，则返回空 url，前端不进行跳转
            if (!oauth2ApproveService.checkForPreApproval(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), clientId, scopes.keySet())) {
                return success(null);
            }
        } else { // 2.2 假设 approved 非 null，说明是场景二
            // 如果计算后不通过，则跳转一个错误链接
            if (!oauth2ApproveService.updateAfterApproval(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), clientId, scopes)) {
                return success(OAuth2Utils.buildUnsuccessfulRedirect(redirectUri, responseType, state, "access_denied", "User denied access"));
            }
        }

        // 3.1 如果是 code 授权码模式，则发放 code 授权码，并重定向
        List<String> approveScopes = convertList(scopes.entrySet(), Map.Entry::getKey, Map.Entry::getValue);
        if (grantTypeEnum == OAuth2GrantTypeEnum.AUTHORIZATION_CODE) {
            return success(getAuthorizationCodeRedirect(getLoginUserId(), client, approveScopes, redirectUri, state));
        }
        // 3.2 如果是 token 则是 implicit 简化模式，则发送 accessToken 访问令牌，并重定向
        return success(getImplicitGrantRedirect(getLoginUserId(), client, approveScopes, redirectUri, state));
    }

    /**
     * 获取授权码
     *
     * @param userId      用户 Id
     * @param client      OAuth2 客户端 Id
     * @param scopes      授权范围
     * @param redirectUri 重定向 URI
     * @param state       状态
     * @return 授权码
     */
    private String getAuthorizationCodeRedirect(Long userId, SystemOAuth2ClientDO client,
                                                List<String> scopes, String redirectUri, String state) {
        // 1. 创建 code 授权码
        String authorizationCode = oauth2GrantService.grantAuthorizationCodeForCode(userId, UserTypeEnum.ADMIN.getValue(), client.getClientId(), scopes, redirectUri, state);
        // 2. 拼接重定向的 URL
        return OAuth2Utils.buildAuthorizationCodeRedirectUri(redirectUri, authorizationCode, state);
    }

    /**
     * 获取简化模式授权码
     *
     * @param userId      用户 Id
     * @param client      OAuth2 客户端 Id
     * @param scopes      授权范围
     * @param redirectUri 重定向 URI
     * @param state       状态
     * @return 授权码
     */
    private String getImplicitGrantRedirect(Long userId, SystemOAuth2ClientDO client, List<String> scopes, String redirectUri, String state) {
        // 1. 创建 access token 访问令牌
        SystemOAuth2AccessTokenDO accessTokenDO = oauth2GrantService.grantImplicit(userId, UserTypeEnum.ADMIN.getValue(), client.getClientId(), scopes);
        Assert.notNull(accessTokenDO, "访问令牌不能为空"); // 防御性检查
        // 2. 拼接重定向的 URL
        return OAuth2Utils.buildImplicitRedirectUri(redirectUri, accessTokenDO.getAccessToken(), state, accessTokenDO.getExpiresTime(), scopes,
                JsonUtils.parseObject(client.getAdditionalInformation(), Map.class));
    }
}
