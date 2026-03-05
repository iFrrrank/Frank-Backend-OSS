package com.frank.cloud.framework.security.config;

import com.frank.cloud.framework.security.core.aop.PreAuthenticatedAspect;
import com.frank.cloud.framework.security.core.context.TransmittableThreadLocalSecurityContextHolderStrategy;
import com.frank.cloud.framework.security.core.filter.TokenAuthenticationFilter;
import com.frank.cloud.framework.security.core.handler.AccessDeniedHandlerImpl;
import com.frank.cloud.framework.security.core.handler.AuthenticationEntryPointImpl;
import com.frank.cloud.framework.security.core.service.SecurityFrameworkService;
import com.frank.cloud.framework.security.core.service.SecurityFrameworkServiceImpl;
import com.frank.cloud.framework.web.core.handler.GlobalExceptionHandler;
import com.frank.cloud.module.api.OAuth2TokenApi;
import com.frank.cloud.module.api.PermissionCommonApi;
import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;

import javax.annotation.Resource;

/**
 * Spring Security 自动配置类，主要用于相关组件的配置
 * 注意，不能和 {@link FrankWebSecurityConfigurerAdapter} 用一个，原因是会导致初始化报错。
 * 参见 <a href="https://stackoverflow.com/questions/53847050/spring-boot-delegatebuilder-cannot-be-null-on-autowiring-authenticationmanager">文档</a> 文档。
 */
@AutoConfiguration
@AutoConfigureOrder(-1) // 目的：先于 Spring Security 自动配置（设置顺序为 0），确保自定义的安全组件比 Spring Boot 默认的 Spring Security 组件先加载，防止默认配置覆盖自定义配置
@EnableConfigurationProperties(SecurityProperties.class) // 开启对 SecurityProperties 的支持。将 application.yml 中相关的配置映射到这个属性类中，方便后续注入使用
public class FrankSecurityAutoConfiguration {

    @Resource
    private SecurityProperties securityProperties;

    /**
     * 处理用户未登录拦截的切面的 Bean
     */
    @Bean
    public PreAuthenticatedAspect preAuthenticatedAspect() {
        return new PreAuthenticatedAspect();
    }

    /**
     * 认证失败处理类 Bean
     * 处理 “未认证（没登录 / Token 失效）” 的情况
     */
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new AuthenticationEntryPointImpl();
    }

    /**
     * 权限不够处理器 Bean
     */
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new AccessDeniedHandlerImpl();
    }

    /**
     * Spring Security 加密器
     * 考虑到安全性，这里采用 BCryptPasswordEncoder 加密器
     *
     * @see <a href="http://stackabuse.com/password-encoding-with-spring-security/">Password Encoding with Spring Security</a>
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(securityProperties.getPasswordEncoderLength());
    }

    /**
     * Token 认证过滤器 Bean
     */
    @Bean
    public TokenAuthenticationFilter authenticationTokenFilter(GlobalExceptionHandler globalExceptionHandler, OAuth2TokenApi oauth2TokenApi) {
        return new TokenAuthenticationFilter(securityProperties, globalExceptionHandler, oauth2TokenApi);
    }

    /**
     * 简化 Controller 层的权限判断代码。当请求到达时，Spring 会调用 SecurityFrameworkServiceImpl.hasPermission 方法去比对权限
     */
    @Bean("ss") // 使用 Spring Security 的缩写，方便使用
    public SecurityFrameworkService securityFrameworkService(PermissionCommonApi permissionApi) {
        return new SecurityFrameworkServiceImpl(permissionApi);
    }

    /**
     * 跨线程的 Security 上下文策略
     * 默认情况下，Spring Security 将登录用户信息保存在 ThreadLocal 中。这意味着如果开启了子线程（如 @Async）或者使用了线程池，子线程是拿不到用户信息的
     * 声明调用 {@link SecurityContextHolder#setStrategyName(String)} 方法，
     * 设置使用 {@link TransmittableThreadLocalSecurityContextHolderStrategy} 作为 Security 的上下文策略
     */
    @Bean
    public MethodInvokingFactoryBean securityContextHolderMethodInvokingFactoryBean() {
        // 利用反射（MethodInvokingFactoryBean）修改了 SecurityContextHolder 的底层策略
        MethodInvokingFactoryBean methodInvokingFactoryBean = new MethodInvokingFactoryBean();
        methodInvokingFactoryBean.setTargetClass(SecurityContextHolder.class);
        methodInvokingFactoryBean.setTargetMethod("setStrategyName");
        // 使用跨线程的上下文策略，确保上下文可以在父子线程之间、甚至在线程池复用的情况下被安全地传递
        methodInvokingFactoryBean.setArguments(TransmittableThreadLocalSecurityContextHolderStrategy.class.getName());
        return methodInvokingFactoryBean;
    }
}
