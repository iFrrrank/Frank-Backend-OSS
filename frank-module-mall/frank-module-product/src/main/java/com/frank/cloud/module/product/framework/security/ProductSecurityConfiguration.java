package com.frank.cloud.module.product.framework.security;

import com.frank.cloud.framework.security.config.AuthorizeRequestsCustomizer;
import com.frank.cloud.module.constants.RpcConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;

@Configuration(proxyBeanMethods = false, value = "ProductSecurityConfiguration")
public class ProductSecurityConfiguration {

    @Bean("productAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry) {
                // Swagger 接口文档
                registry.antMatchers("/v3/api-docs/**").permitAll() // 元数据
                        .antMatchers("/v3/api-docs").permitAll() // Swagger UI
                        .antMatchers("/swagger-ui/**").permitAll() // Swagger UI
                        .antMatchers("/swagger-ui/index.html").permitAll() // Swagger UI
                        .antMatchers("/swagger-ui.html").permitAll() // Swagger UI
                        .antMatchers("/**").permitAll(); // Swagger UI
                // Druid 监控
                registry.antMatchers("/druid/**").anonymous();
                // Spring Boot Actuator 的安全配置
                registry.antMatchers("/actuator").anonymous()
                        .antMatchers("/actuator/**").anonymous();
                // RPC 服务的安全配置
                registry.antMatchers(RpcConstants.PRODUCT_SERVER_PREFIX + "/**").permitAll();
            }
        };
    }
}
