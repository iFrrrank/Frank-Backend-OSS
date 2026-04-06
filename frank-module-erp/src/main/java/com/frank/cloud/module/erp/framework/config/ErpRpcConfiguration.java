package com.frank.cloud.module.erp.framework.config;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.FileApi;
import com.frank.cloud.module.api.SmsCodeApi;
import com.frank.cloud.module.api.WebSocketSenderApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, FileApi.class, SmsCodeApi.class, WebSocketSenderApi.class})
public class ErpRpcConfiguration {

}
