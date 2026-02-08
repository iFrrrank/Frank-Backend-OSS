package com.frank.cloud.module.system.framework.sms.core.client;

import com.frank.cloud.module.system.framework.sms.core.property.SystemSmsChannelProperties;

/**
 * 短信客户端的工厂接口
 */
public interface SystemSmsClientFactory {

    /**
     * 获得短信 Client
     *
     * @param channelId 渠道编号
     * @return 短信 Client
     */
    SystemSmsClient getSmsClient(Long channelId);

    /**
     * 获得短信 Client
     *
     * @param channelCode 渠道编码
     * @return 短信 Client
     */
    SystemSmsClient getSmsClient(String channelCode);

    /**
     * 创建短信 Client
     *
     * @param properties 配置对象
     * @return 短信 Client
     */
    SystemSmsClient createOrUpdateSmsClient(SystemSmsChannelProperties properties);
}
