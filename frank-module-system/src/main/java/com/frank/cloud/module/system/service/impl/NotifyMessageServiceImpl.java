package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.module.system.entity.NotifyMessageDO;
import com.frank.cloud.module.system.mapper.NotifyMessageMapper;
import com.frank.cloud.module.system.service.NotifyMessageService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

@Service
@Validated
public class NotifyMessageServiceImpl implements NotifyMessageService {

    @Resource
    private NotifyMessageMapper notifyMessageMapper;

    /**
     * 获取站内信
     *
     * @param id 站内信 Id
     * @return 站内信
     */
    @Override
    public NotifyMessageDO getNotifyMessage(Long id) {
        return notifyMessageMapper.selectById(id);
    }
}
