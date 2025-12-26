package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SmsChannelPageReqVO;
import com.frank.cloud.module.system.entity.vo.SmsChannelSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClient;

import javax.validation.Valid;
import java.util.List;

public interface SmsChannelService {

    /**
     * 创建短信渠道
     *
     * @param createReqVO 创建短信渠道请求
     * @return 短信渠道 Id
     */
    Long createSmsChannel(@Valid SmsChannelSaveReqVO createReqVO);

    /**
     * 更新短信渠道
     *
     * @param updateReqVO 更新短信渠道请求
     */
    void updateSmsChannel(@Valid SmsChannelSaveReqVO updateReqVO);

    /**
     * 删除短信渠道
     *
     * @param id 短信渠道 Id
     */
    void deleteSmsChannel(Long id);

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    SmsChannelDO getSmsChannel(Long id);

    /**
     * 获取短信渠道分页列表
     *
     * @param pageReqVO 短信渠道分页请求
     * @return 短信渠道分页列表
     */
    PageResult<SmsChannelDO> getSmsChannelPage(SmsChannelPageReqVO pageReqVO);

    /**
     * 获取短信渠道精简列表
     *
     * @return 短信渠道精简列表
     */
    List<SmsChannelDO> getSmsChannelList();

    /**
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    SmsClient getSmsClient(Long id);

    /**
     * 获取短信客户端
     *
     * @param channelCode 短信渠道编码
     * @return 短信客户端
     */
    SmsClient getSmsClient(String channelCode);
}
