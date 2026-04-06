package com.frank.cloud.module.crm.framework.config;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.OperateLogApi;
import com.frank.cloud.module.api.PermissionApi;
import com.frank.cloud.module.api.PostApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, DeptApi.class, PostApi.class, OperateLogApi.class, BpmProcessInstanceApi.class, PermissionApi.class})
public class CrmRpcConfiguration {

}
