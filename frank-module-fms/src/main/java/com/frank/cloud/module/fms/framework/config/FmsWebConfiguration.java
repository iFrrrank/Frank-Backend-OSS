package com.frank.cloud.module.fms.framework.config;

import com.frank.cloud.framework.swagger.config.FrankSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class FmsWebConfiguration {

    @Bean
    public GroupedOpenApi fmsGroupedOpenApi() {
        return FrankSwaggerAutoConfiguration.buildGroupedOpenApi("fms");
    }
}
