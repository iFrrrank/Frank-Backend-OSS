package com.frank.cloud.module.system.framework.sms.core.client.impl;

import com.frank.cloud.module.system.framework.sms.core.client.SmsClient;
import com.frank.cloud.module.system.framework.sms.core.property.SmsChannelProperties;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractSmsClient implements SmsClient {

    /**
     * 短信渠道配置
     */
    protected volatile SmsChannelProperties properties;

    public AbstractSmsClient(SmsChannelProperties properties) {
        this.properties = properties;
    }

    /**
     * 初始化
     */
    public final void init() {
        doInit();
        log.debug("[init][配置({})初始化完成]", properties);
    }

    /**
     * 自定义初始化
     */
    protected abstract void doInit();

    /**
     * 获取短信渠道 Id
     *
     * @return 渠道 Id
     */
    @Override
    public Long getId() {
        return properties.getId();
    }

    /**
     * 刷新短信客户端
     *
     * @param properties 配置对象
     */
    public final void refresh(SmsChannelProperties properties) {
        // 判断是否更新
        if (properties.equals(this.properties)) {
            return;
        }
        log.info("[refresh][配置({})发生变化，重新初始化]", properties);
        this.properties = properties;
        // 初始化
        this.init();
    }
}
