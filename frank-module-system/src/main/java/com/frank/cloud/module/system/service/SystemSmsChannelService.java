package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemSmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClient;

import javax.validation.Valid;
import java.util.List;

public interface SystemSmsChannelService {

    /**
     * 创建短信渠道
     *
     * @param createReqVO 创建短信渠道请求
     * @return 短信渠道 Id
     */
    Long createSmsChannel(@Valid SystemSmsChannelSaveReqVO createReqVO);

    /**
     * 更新短信渠道
     *
     * @param updateReqVO 更新短信渠道请求
     */
    void updateSmsChannel(@Valid SystemSmsChannelSaveReqVO updateReqVO);

    /**
     * 删除短信渠道
     *
     * @param id 短信渠道 Id
     */
    void deleteSmsChannel(Long id);

    /**
     * 批量删除短信渠道
     *
     * @param ids 短信渠道 Ids
     */
    void deleteSmsChannelList(List<Long> ids);

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    SystemSmsChannelDO getSmsChannel(Long id);

    /**
     * 获取短信渠道分页列表
     *
     * @param pageReqVO 短信渠道分页请求
     * @return 短信渠道分页列表
     */
    PageResult<SystemSmsChannelDO> getSmsChannelPage(SystemSmsChannelPageReqVO pageReqVO);

    /**
     * 获取短信渠道精简列表
     *
     * @return 短信渠道精简列表
     */
    List<SystemSmsChannelDO> getSmsChannelList();

    /**
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    SystemSmsClient getSystemSmsClient(Long id);

    /**
     * 获取短信客户端
     *
     * @param channelCode 短信渠道编码
     * @return 短信客户端
     */
    SystemSmsClient getSystemSmsClient(String channelCode);
}
