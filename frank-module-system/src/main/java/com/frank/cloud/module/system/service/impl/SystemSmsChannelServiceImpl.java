package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemSmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClient;
import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClientFactory;
import com.frank.cloud.module.system.framework.sms.core.property.SystemSmsChannelProperties;
import com.frank.cloud.module.system.mapper.SystemSmsChannelMapper;
import com.frank.cloud.module.system.service.SystemSmsChannelService;
import com.frank.cloud.module.system.service.SystemSmsTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_HAS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_NOT_EXISTS;

@Service
@Slf4j
public class SystemSmsChannelServiceImpl implements SystemSmsChannelService {

    @Resource
    private SystemSmsClientFactory smsClientFactory;

    @Resource
    private SystemSmsChannelMapper smsChannelMapper;

    @Resource
    private SystemSmsTemplateService smsTemplateService;

    /**
     * 创建短信渠道
     *
     * @param createReqVO 创建短信渠道请求
     * @return 短信渠道 Id
     */
    @Override
    public Long createSmsChannel(SystemSmsChannelSaveReqVO createReqVO) {
        SystemSmsChannelDO channel = BeanUtils.toBean(createReqVO, SystemSmsChannelDO.class);
        smsChannelMapper.insert(channel);
        return channel.getId();
    }

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    @Override
    public SystemSmsChannelDO getSmsChannel(Long id) {
        return smsChannelMapper.selectById(id);
    }

    /**
     * 更新短信渠道
     *
     * @param updateReqVO 更新短信渠道请求
     */
    @Override
    public void updateSmsChannel(SystemSmsChannelSaveReqVO updateReqVO) {
        // 校验短信渠道是否存在
        validateSmsChannelExists(updateReqVO.getId());
        // 更新
        SystemSmsChannelDO updateObj = BeanUtils.toBean(updateReqVO, SystemSmsChannelDO.class);
        smsChannelMapper.updateById(updateObj);
    }

    /**
     * 删除短信渠道
     *
     * @param id 短信渠道 Id
     */
    @Override
    public void deleteSmsChannel(Long id) {
        // 校验短信渠道是否存在
        validateSmsChannelExists(id);
        // 校验是否有在使用该账号的模版
        if (smsTemplateService.getSmsTemplateCountByChannelId(id) > 0) {
            throw exception(SMS_CHANNEL_HAS_CHILDREN);
        }
        // 删除
        smsChannelMapper.deleteById(id);
    }

    /**
     * 批量删除短信渠道
     *
     * @param ids 短信渠道 Ids
     */
    @Override
    public void deleteSmsChannelList(List<Long> ids) {
        // 1. 校验是否有在使用该账号的模版
        ids.forEach(id -> {
            if (smsTemplateService.getSmsTemplateCountByChannelId(id) > 0) {
                throw exception(SMS_CHANNEL_HAS_CHILDREN);
            }
        });

        // 2. 批量删除
        smsChannelMapper.deleteByIds(ids);
    }

    /**
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    @Override
    public SystemSmsClient getSystemSmsClient(Long id) {
        SystemSmsChannelDO channel = smsChannelMapper.selectById(id);
        SystemSmsChannelProperties properties = BeanUtils.toBean(channel, SystemSmsChannelProperties.class);
        return smsClientFactory.createOrUpdateSmsClient(properties);
    }

    /**
     * 获取短信客户端
     *
     * @param channelCode 短信渠道编码
     * @return 短信客户端
     */
    @Override
    public SystemSmsClient getSystemSmsClient(String channelCode) {
        return smsClientFactory.getSmsClient(channelCode);
    }

    /**
     * 校验短信渠道是否存在
     *
     * @param id 短信渠道 Id
     */
    private void validateSmsChannelExists(Long id) {
        SystemSmsChannelDO channel = smsChannelMapper.selectById(id);
        if (channel == null) {
            throw exception(SMS_CHANNEL_NOT_EXISTS);
        }
    }

    /**
     * 获取短信渠道分页列表
     *
     * @param pageReqVO 短信渠道分页请求
     * @return 短信渠道分页列表
     */
    @Override
    public PageResult<SystemSmsChannelDO> getSmsChannelPage(SystemSmsChannelPageReqVO pageReqVO) {
        return smsChannelMapper.selectPage(pageReqVO);
    }

    /**
     * 获取短信渠道精简列表
     *
     * @return 短信渠道精简列表
     */
    @Override
    public List<SystemSmsChannelDO> getSmsChannelList() {
        return smsChannelMapper.selectList();
    }
}
