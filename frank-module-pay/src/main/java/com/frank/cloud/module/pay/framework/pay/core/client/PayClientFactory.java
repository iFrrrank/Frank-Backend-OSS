package com.frank.cloud.module.pay.framework.pay.core.client;

/**
 * 支付客户端的工厂接口
 */
public interface PayClientFactory {

    /**
     * 获取支付客户端
     *
     * @param channelId 支付渠道 Id
     * @return 支付客户端
     */
    PayClient getPayClient(Long channelId);

    /**
     * 创建支付客户端
     *
     * @param channelId   支付渠道 Id
     * @param channelCode 支付渠道编码
     * @param config      支付配置
     * @param <T>         PayClientConfig 配置
     * @return 支付客户端
     */
    <T extends PayClientConfig> PayClient createOrUpdatePayClient(Long channelId, String channelCode, T config);
}
