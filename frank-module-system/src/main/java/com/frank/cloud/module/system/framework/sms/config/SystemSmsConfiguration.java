package com.frank.cloud.module.system.framework.sms.config;

import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClientFactory;
import com.frank.cloud.module.system.framework.sms.core.client.impl.SmsClientFactoryImpl;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 短信配置类，包括短信客户端、短信验证码两部分
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(SystemSmsCodeProperties.class)
public class SystemSmsConfiguration {

    @Bean
    public SystemSmsClientFactory smsClientFactory() {
        return new SmsClientFactoryImpl();
    }
}
