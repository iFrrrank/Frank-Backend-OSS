package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.NotifyMessageDO;
import com.frank.cloud.module.system.entity.vo.NotifyMessagePageReqVO;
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

    /**
     * 获取站内信分页列表
     *
     * @param pageVO 站内信分页请求
     * @return 站内信分页列表
     */
    @Override
    public PageResult<NotifyMessageDO> getNotifyMessagePage(NotifyMessagePageReqVO pageVO) {
        return notifyMessageMapper.selectPage(pageVO);
    }
}
