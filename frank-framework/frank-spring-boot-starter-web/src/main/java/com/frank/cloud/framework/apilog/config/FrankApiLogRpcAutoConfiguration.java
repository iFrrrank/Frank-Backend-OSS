package com.frank.cloud.framework.apilog.config;

import com.frank.cloud.module.api.ApiAccessLogApi;
import com.frank.cloud.module.api.ApiErrorLogApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * API 日志使用到 Feign 的配置项
 */
@AutoConfiguration
@EnableFeignClients(clients = {ApiAccessLogApi.class, ApiErrorLogApi.class})
public class FrankApiLogRpcAutoConfiguration {
}
