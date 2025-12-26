package com.frank.cloud.module.system.framework.sms.core.client.service;

import com.frank.cloud.module.system.framework.sms.core.property.SmsChannelProperties;

/**
 * 短信客户端的工厂接口
 */
public interface SmsClientFactory {

    /**
     * 创建短信 Client
     *
     * @param properties 配置对象
     */
    void createOrUpdateSmsClient(SmsChannelProperties properties);

    /**
     * 获取短信 Client
     *
     * @param channelCode 短信渠道编码
     * @return 短信 Client
     */
    SmsClient getSmsClient(String channelCode);

    /**
     * 获取短信 Client
     *
     * @param channelId 短信渠道 Id
     * @return 短信 Client
     */
    SmsClient getSmsClient(Long channelId);
}
