package com.frank.cloud.framework.security.config;

import com.frank.cloud.framework.security.core.rpc.LoginUserRequestInterceptor;
import com.frank.cloud.module.api.OAuth2TokenApi;
import com.frank.cloud.module.api.PermissionCommonApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Security 使用到 Feign 的配置项
 */
@AutoConfiguration
@EnableFeignClients(clients = {OAuth2TokenApi.class, PermissionCommonApi.class})// 主要是引入相关的 API 服务
public class FrankSecurityRpcAutoConfiguration {

    @Bean
    public LoginUserRequestInterceptor loginUserRequestInterceptor() {
        return new LoginUserRequestInterceptor();
    }
}
