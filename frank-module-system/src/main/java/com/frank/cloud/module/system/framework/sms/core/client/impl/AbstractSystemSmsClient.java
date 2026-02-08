package com.frank.cloud.module.system.framework.sms.core.client.impl;

import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClient;
import com.frank.cloud.module.system.framework.sms.core.property.SystemSmsChannelProperties;
import lombok.extern.slf4j.Slf4j;

/**
 * 短信客户端的抽象类，提供模板方法，减少子类的冗余代码
 */
@Slf4j
public abstract class AbstractSystemSmsClient implements SystemSmsClient {

    /**
     * 短信渠道配置
     */
    protected volatile SystemSmsChannelProperties properties;

    public AbstractSystemSmsClient(SystemSmsChannelProperties properties) {
        this.properties = properties;
    }

    /**
     * 初始化
     */
    public final void init() {
        log.debug("[init][配置({})初始化完成]", properties);
    }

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
    public final void refresh(SystemSmsChannelProperties properties) {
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
