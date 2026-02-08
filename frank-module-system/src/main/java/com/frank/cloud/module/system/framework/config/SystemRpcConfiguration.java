package com.frank.cloud.module.system.framework.config;

import com.frank.cloud.module.api.FileApi;
import com.frank.cloud.module.api.SmsCodeApi;
import com.frank.cloud.module.api.WebSocketSenderApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {FileApi.class, SmsCodeApi.class, WebSocketSenderApi.class})
public class SystemRpcConfiguration {
}
