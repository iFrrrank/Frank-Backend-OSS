package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.NotifyMessageDO;

public interface NotifyMessageService {

    /**
     * 获取站内信
     *
     * @param id 站内信 Id
     * @return 站内信
     */
    NotifyMessageDO getNotifyMessage(Long id);
}
