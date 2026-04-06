package com.frank.cloud.module.pay.framework.pay.core.client.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReflectUtil;
import com.frank.cloud.module.enums.PayChannelEnum;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientFactory;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayAppPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayBarPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayPcPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayQrPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayWapPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.wallet.WalletPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxAppPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxBarPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxLitePayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxNativePayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxPubPayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxWapPayClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static com.frank.cloud.module.enums.PayChannelEnum.ALIPAY_APP;
import static com.frank.cloud.module.enums.PayChannelEnum.ALIPAY_BAR;
import static com.frank.cloud.module.enums.PayChannelEnum.ALIPAY_PC;
import static com.frank.cloud.module.enums.PayChannelEnum.ALIPAY_QR;
import static com.frank.cloud.module.enums.PayChannelEnum.ALIPAY_WAP;
import static com.frank.cloud.module.enums.PayChannelEnum.WALLET;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_APP;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_BAR;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_LITE;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_NATIVE;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_PUB;
import static com.frank.cloud.module.enums.PayChannelEnum.WX_WAP;

/**
 * 支付客户端的工厂实现类
 */
@Slf4j
@Component
public class PayClientFactoryImpl implements PayClientFactory {

    /**
     * 支付客户端 Map
     * key：渠道编号
     */
    private final ConcurrentMap<Long, AbstractPayClient<?>> clients = new ConcurrentHashMap<>();

    /**
     * 支付客户端 Class Map
     */
    private final Map<PayChannelEnum, Class<? extends PayClient<?>>> clientClass = new ConcurrentHashMap<>();

    public PayClientFactoryImpl() {
        // 微信支付客户端
        clientClass.put(WX_PUB, WxPubPayClient.class);
        clientClass.put(WX_LITE, WxLitePayClient.class);
        clientClass.put(WX_APP, WxAppPayClient.class);
        clientClass.put(WX_BAR, WxBarPayClient.class);
        clientClass.put(WX_NATIVE, WxNativePayClient.class);
        clientClass.put(WX_WAP, WxWapPayClient.class);
        // 支付包支付客户端
        clientClass.put(ALIPAY_WAP, AlipayWapPayClient.class);
        clientClass.put(ALIPAY_QR, AlipayQrPayClient.class);
        clientClass.put(ALIPAY_APP, AlipayAppPayClient.class);
        clientClass.put(ALIPAY_PC, AlipayPcPayClient.class);
        clientClass.put(ALIPAY_BAR, AlipayBarPayClient.class);
        // 钱包支付客户端
        clientClass.put(WALLET, WalletPayClient.class);
    }

    /**
     * 获取支付客户端
     *
     * @param channelId 支付渠道 Id
     * @return 支付客户端
     */
    @Override
    public PayClient getPayClient(Long channelId) {
        AbstractPayClient<?> client = clients.get(channelId);
        if (client == null) {
            log.error("[getPayClient][渠道编号({})找不到客户端]", channelId);
        }
        return client;
    }

    /**
     * 创建支付客户端
     *
     * @param channelId   支付渠道 Id
     * @param channelCode 支付渠道编码
     * @param config      支付配置
     * @param <T>         PayClientConfig 配置
     * @return 支付客户端
     */
    @Override
    public <T extends PayClientConfig> PayClient createOrUpdatePayClient(Long channelId, String channelCode, T config) {
        AbstractPayClient<T> client = (AbstractPayClient<T>) clients.get(channelId);
        if (client == null) {
            client = this.createPayClient(channelId, channelCode, config);
            client.init();
            clients.put(client.getId(), client);
        } else {
            client.refresh(config);
        }
        return client;
    }

    private <T extends PayClientConfig> AbstractPayClient<T> createPayClient(Long channelId, String channelCode, T config) {
        PayChannelEnum channelEnum = PayChannelEnum.getByCode(channelCode);
        Assert.notNull(channelEnum, String.format("支付渠道(%s)为空", channelCode));
        Class<?> payClientClass = clientClass.get(channelEnum);
        Assert.notNull(payClientClass, String.format("支付渠道(%s)Class 为空", channelCode));
        return (AbstractPayClient<T>) ReflectUtil.newInstance(payClientClass, channelId, config);
    }
}
