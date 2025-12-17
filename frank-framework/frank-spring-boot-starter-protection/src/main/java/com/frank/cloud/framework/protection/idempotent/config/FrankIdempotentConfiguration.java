package com.frank.cloud.framework.protection.idempotent.config;

import com.frank.cloud.framework.protection.idempotent.core.aop.IdempotentAspect;
import com.frank.cloud.framework.protection.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.frank.cloud.framework.protection.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;
import com.frank.cloud.framework.protection.idempotent.core.keyresolver.impl.ExpressionIdempotentKeyResolver;
import com.frank.cloud.framework.protection.idempotent.core.keyresolver.impl.UserIdempotentKeyResolver;
import com.frank.cloud.framework.protection.idempotent.core.redis.IdempotentRedisDAO;
import com.frank.cloud.framework.redis.config.FrankRedisAutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

@AutoConfiguration(after = FrankRedisAutoConfiguration.class)
public class FrankIdempotentConfiguration {

    @Bean
    public IdempotentAspect idempotentAspect(List<IdempotentKeyResolver> keyResolvers, IdempotentRedisDAO idempotentRedisDAO) {
        return new IdempotentAspect(keyResolvers, idempotentRedisDAO);
    }

    @Bean
    public IdempotentRedisDAO idempotentRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new IdempotentRedisDAO(stringRedisTemplate);
    }

    // ========== 各种 IdempotentKeyResolver Bean ==========

    @Bean
    public DefaultIdempotentKeyResolver defaultIdempotentKeyResolver() {
        return new DefaultIdempotentKeyResolver();
    }

    @Bean
    public UserIdempotentKeyResolver userIdempotentKeyResolver() {
        return new UserIdempotentKeyResolver();
    }

    @Bean
    public ExpressionIdempotentKeyResolver expressionIdempotentKeyResolver() {
        return new ExpressionIdempotentKeyResolver();
    }
}
