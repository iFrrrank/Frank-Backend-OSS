package com.frank.cloud.framework.protection.signature.config;

import com.frank.cloud.framework.protection.signature.core.aop.ApiSignatureAspect;
import com.frank.cloud.framework.protection.signature.core.redis.ApiSignatureRedisDAO;
import com.frank.cloud.framework.redis.config.FrankRedisAutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * HTTP API 签名的自动配置类
 */
@AutoConfiguration(after = FrankRedisAutoConfiguration.class)
public class FrankApiSignatureAutoConfiguration {

    @Bean
    public ApiSignatureAspect signatureAspect(ApiSignatureRedisDAO signatureRedisDAO) {
        return new ApiSignatureAspect(signatureRedisDAO);
    }

    @Bean
    public ApiSignatureRedisDAO signatureRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new ApiSignatureRedisDAO(stringRedisTemplate);
    }
}
