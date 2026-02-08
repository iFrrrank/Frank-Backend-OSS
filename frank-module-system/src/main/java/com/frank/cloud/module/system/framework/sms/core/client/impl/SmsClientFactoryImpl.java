package com.frank.cloud.module.system.framework.sms.core.client.impl;

import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClient;
import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClientFactory;
import com.frank.cloud.module.system.framework.sms.core.enums.SystemSmsChannelEnum;
import com.frank.cloud.module.system.framework.sms.core.property.SystemSmsChannelProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 短信客户端工厂接口
 */
@Validated
@Slf4j
public class SmsClientFactoryImpl implements SystemSmsClientFactory {

    /**
     * 短信客户端 Map
     * key：渠道编号，使用 {@link SystemSmsChannelProperties#getId()}
     */
    private final ConcurrentMap<Long, AbstractSystemSmsClient> channelIdClients = new ConcurrentHashMap<>();

    /**
     * 短信客户端 Map
     * key：渠道编码，使用 {@link SystemSmsChannelProperties#getCode()} ()}
     * 注意，一些场景下，需要获得某个渠道类型的客户端，所以需要使用它。
     * 例如说，解析短信接收结果，是相对通用的，不需要使用某个渠道编号的 {@link #channelIdClients}
     */
    private final ConcurrentMap<String, AbstractSystemSmsClient> channelCodeClients = new ConcurrentHashMap<>();

    public SmsClientFactoryImpl() {
        // 初始化 channelCodeClients 集合
        Arrays.stream(SystemSmsChannelEnum.values()).forEach(channel -> {
            // 创建一个空的 SystemSmsChannelProperties 对象
            SystemSmsChannelProperties properties = new SystemSmsChannelProperties().setCode(channel.getCode())
                    .setApiKey("default default").setApiSecret("default");
            // 创建 Sms 客户端
            AbstractSystemSmsClient smsClient = createSmsClient(properties);
            channelCodeClients.put(channel.getCode(), smsClient);
        });
    }

    @Override
    public SystemSmsClient getSmsClient(Long channelId) {
        return channelIdClients.get(channelId);
    }

    @Override
    public SystemSmsClient getSmsClient(String channelCode) {
        return channelCodeClients.get(channelCode);
    }

    @Override
    public SystemSmsClient createOrUpdateSmsClient(SystemSmsChannelProperties properties) {
        AbstractSystemSmsClient client = channelIdClients.get(properties.getId());
        if (client == null) {
            client = this.createSmsClient(properties);
            client.init();
            channelIdClients.put(client.getId(), client);
        } else {
            client.refresh(properties);
        }
        return client;
    }

    private AbstractSystemSmsClient createSmsClient(SystemSmsChannelProperties properties) {
        SystemSmsChannelEnum channelEnum = SystemSmsChannelEnum.getByCode(properties.getCode());
        Assert.notNull(channelEnum, String.format("渠道类型(%s) 为空", channelEnum));
        // 创建客户端
        switch (channelEnum) {
            case ALIYUN:
                return new AliyunSmsClient(properties);
            case DEBUG_DING_TALK:
                return new DebugDingTalkSmsClient(properties);
            case TENCENT:
                return new TencentSmsClient(properties);
            case HUAWEI:
                return new HuaweiSmsClient(properties);
            case QINIU:
                return new QiniuSmsClient(properties);
        }
        // 创建失败，错误日志 + 抛出异常
        log.error("[createSmsClient][配置({}) 找不到合适的客户端实现]", properties);
        throw new IllegalArgumentException(String.format("配置(%s) 找不到合适的客户端实现", properties));
    }
}
