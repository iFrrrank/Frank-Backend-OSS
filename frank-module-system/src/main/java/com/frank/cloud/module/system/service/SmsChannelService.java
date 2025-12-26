package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SmsChannelDO;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClient;

public interface SmsChannelService {

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    SmsChannelDO getSmsChannel(Long id);

    /**
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    SmsClient getSmsClient(Long id);
}
