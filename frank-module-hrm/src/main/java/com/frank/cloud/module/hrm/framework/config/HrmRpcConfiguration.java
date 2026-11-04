package com.frank.cloud.module.hrm.framework.config;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.NotifyMessageSendApi;
import com.frank.cloud.module.api.OperateLogApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, DeptApi.class, OperateLogApi.class, BpmProcessInstanceApi.class, NotifyMessageSendApi.class})
public class HrmRpcConfiguration {

}
