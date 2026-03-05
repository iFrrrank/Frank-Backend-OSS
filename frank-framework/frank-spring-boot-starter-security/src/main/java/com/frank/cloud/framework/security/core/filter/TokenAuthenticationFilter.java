package com.frank.cloud.framework.security.core.filter;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.servlet.ServletUtils;
import com.frank.cloud.framework.security.config.SecurityProperties;
import com.frank.cloud.framework.security.core.LoginUser;
import com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils;
import com.frank.cloud.framework.web.core.handler.GlobalExceptionHandler;
import com.frank.cloud.framework.web.core.util.WebFrameworkUtils;
import com.frank.cloud.module.api.OAuth2TokenApi;
import com.frank.cloud.module.api.dto.OAuth2AccessTokenCheckRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * Token 过滤器：拦截每一个 HTTP 请求，从 Header 中提取 Token，然后调用 OAuth2TokenApi（可能是本地方法，也可能是 Feign 远程调用）去校验 Token 的有效性。
 * 验证通过后，获取 {@link LoginUser} 信息，并加入到 Spring Security 全局上下文（SecurityContext）中
 */
@RequiredArgsConstructor
@Slf4j
// 继承 OncePerRequestFilter：确保一次 HTTP 请求只经过该过滤器一次（避免在内部 forward 转发时被重复执行）
public class TokenAuthenticationFilter extends OncePerRequestFilter {

    private final SecurityProperties securityProperties;

    private final GlobalExceptionHandler globalExceptionHandler;

    private final OAuth2TokenApi oauth2TokenApi;

    /**
     * token 过滤器
     *
     * @param request  HttpServletRequest 请求
     * @param response HttpServletResponse 响应
     * @param chain    FilterChain 过滤连
     * @throws ServletException ServletException 异常
     * @throws IOException      IOException
     */
    @Override
    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain chain) throws ServletException, IOException {
        // 情况一，基于 header[login-user] 获取用户，例如说来自 Gateway 或者其它服务透传
        LoginUser loginUser = buildLoginUserByHeader(request);

        // 情况二，基于 Token 获取用户
        // 注意，这里主要满足直接使用 Nginx 直接转发到 Spring Cloud 服务的场景
        if (loginUser == null) {
            String token = SecurityFrameworkUtils.obtainAuthorization(request, securityProperties.getTokenHeader(), securityProperties.getTokenParameter());
            if (StrUtil.isNotEmpty(token)) {
                Integer userType = WebFrameworkUtils.getLoginUserType(request);
                try {
                    // 基于 token 构建登录用户
                    loginUser = buildLoginUserByToken(token, userType);
                    if (loginUser == null) {
                        return;
                    }
                } catch (Throwable ex) {
                    CommonResult<?> result = globalExceptionHandler.allExceptionHandler(request, ex);
                    ServletUtils.writeJSON(response, result);
                    return;
                }
            }
        }

        // 设置当前用户
        if (loginUser != null) {
            SecurityFrameworkUtils.setLoginUser(loginUser, request);
        }
        // 继续过滤链
        chain.doFilter(request, response);

        // 在普通 Filter 中，通常需要在 finally 块中清理上下文
        // 但如果集成了 Spring Security，其自带的 SecurityContextPersistenceFilter 会在请求结束时自动清理，
        // 所以这里可以不用手动 SecurityContextHolder.clearContext()
    }

    /**
     * 通过 token 和用户类型来构建当前用户
     *
     * @param token    访问 token
     * @param userType 用户类型
     * @return 用户详情 {@link LoginUser}
     */
    private LoginUser buildLoginUserByToken(String token, Integer userType) {
        try {
            // 校验访问令牌
            OAuth2AccessTokenCheckRespDTO accessToken = oauth2TokenApi.checkAccessToken(token).getCheckedData();
            if (accessToken == null) {
                return null;
            }
            // 有用户类型，但是不匹配，抛出异常：无权限
            // 注意：只有 /admin-api/* 和 /app-api/* 有 userType，才需要比对用户类型
            // 类似 WebSocket 的 /ws/* 连接地址，是不需要比对用户类型的
            if (userType != null && ObjectUtil.notEqual(accessToken.getUserType(), userType)) {
                throw new AccessDeniedException("错误的用户类型");
            }
            // 构建登录用户
            return new LoginUser()
                    .setId(accessToken.getUserId())
                    .setUserType(accessToken.getUserType())
                    .setInfo(accessToken.getUserInfo())
                    // 额外的用户信息
                    .setScopes(accessToken.getScopes());
        } catch (ServiceException serviceException) {
            // 校验 Token 不通过时，考虑到一些接口是无需登录的，所以直接返回 null 即可
            return null;
        }
    }

    /**
     * 基于 header[login-user] 获取用户，例如说来自 Gateway 或者其它服务透传
     *
     * @param request HttpServletRequest
     * @return {@link LoginUser}
     */
    @SneakyThrows
    private LoginUser buildLoginUserByHeader(HttpServletRequest request) {
        String loginUserStr = request.getHeader(SecurityFrameworkUtils.LOGIN_USER_HEADER);
        if (StrUtil.isEmpty(loginUserStr)) {
            return null;
        }
        try {
            // 解码，解决中文乱码问题
            loginUserStr = URLDecoder.decode(loginUserStr, StandardCharsets.UTF_8.name());
            return JsonUtils.parseObject(loginUserStr, LoginUser.class);
        } catch (Exception ex) {
            log.error("[buildLoginUserByHeader][解析 LoginUser({}) 发生异常]", loginUserStr, ex);
            throw ex;
        }
    }
}
