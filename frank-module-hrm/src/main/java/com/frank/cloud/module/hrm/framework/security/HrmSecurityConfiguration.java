package com.frank.cloud.module.hrm.framework.security;

import com.frank.cloud.framework.security.config.AuthorizeRequestsCustomizer;
import com.frank.cloud.module.constants.RpcConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;

/**
 * Hrm 模块的 Security 配置
 */
@Configuration(proxyBeanMethods = false, value = "HrmSecurityConfiguration")
public class HrmSecurityConfiguration {

    @Bean("hrmAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry) {
                // Swagger 接口文档
                registry.antMatchers("/v3/api-docs/**").permitAll()
                        .antMatchers("/webjars/**").permitAll()
                        .antMatchers("/swagger-ui").permitAll()
                        .antMatchers("/swagger-ui/**").permitAll();
                // Druid 监控
                registry.antMatchers("/druid/**").permitAll();
                // Spring Boot Actuator 的安全配置
                registry.antMatchers("/actuator").permitAll()
                        .antMatchers("/actuator/**").permitAll();
                // Spring Boot Admin Server 的安全配置
                // 文件读取
                // RPC 服务的安全配置
                registry.antMatchers(RpcConstants.HRM_SERVER_PREFIX + "/**").permitAll();
            }
        };
    }
}
