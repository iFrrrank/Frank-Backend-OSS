package com.frank.cloud.module.fms.framework.security;

import com.frank.cloud.framework.security.config.AuthorizeRequestsCustomizer;
import com.frank.cloud.module.constants.RpcConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;

@Configuration(proxyBeanMethods = false, value = "FmsSecurityConfiguration")
public class FmsSecurityConfiguration {

    @Bean("fmsAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry) {
                // Swagger 接口文档
                registry.antMatchers("/v3/api-docs/**").permitAll()
                        .antMatchers("/v3/api-docs").permitAll()
                        .antMatchers("/swagger-ui/**").permitAll()
                        .antMatchers("/swagger-ui/index.html").permitAll()
                        .antMatchers("/swagger-ui.html").permitAll()
                        .antMatchers("/**").permitAll();
                // Druid 监控
                registry.antMatchers("/druid/**").anonymous();
                // Spring Boot Actuator 的安全配置
                registry.antMatchers("/actuator").anonymous()
                        .antMatchers("/actuator/**").anonymous();
                // RPC 服务的安全配置
                registry.antMatchers(RpcConstants.FMS_SERVER_PREFIX + "/**").permitAll();
            }
        };
    }
}
