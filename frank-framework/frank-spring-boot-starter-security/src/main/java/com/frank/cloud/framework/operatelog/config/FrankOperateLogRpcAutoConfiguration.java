package com.frank.cloud.framework.operatelog.config;

import com.frank.cloud.module.api.OperateLogApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * OperateLog 使用到 Feign 的配置项
 */
@AutoConfiguration
@EnableFeignClients(clients = {OperateLogApi.class})
public class FrankOperateLogRpcAutoConfiguration {
}
