package com.frank.cloud.module.fms.framework.config;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.FileApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "fmsRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, DeptApi.class, FileApi.class})
public class FmsRpcConfiguration {

}
