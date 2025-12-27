package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.vo.PayChannelCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelUpdateReqVO;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PayChannelService {

    /**
     * 创建支付渠道
     *
     * @param createReqVO 创建支付渠道请求
     * @return 支付渠道 Id
     */
    Long createChannel(@Valid PayChannelCreateReqVO createReqVO);

    /**
     * 更新支付渠道
     *
     * @param updateReqVO 更新支付渠道请求
     */
    void updateChannel(@Valid PayChannelUpdateReqVO updateReqVO);

    /**
     * 删除支付渠道
     *
     * @param id 支付渠道 Id
     */
    void deleteChannel(Long id);

    /**
     * 获取支付渠道
     *
     * @param id 支付渠道 Id
     * @return 支付渠道
     */
    PayChannelDO getChannel(Long id);

    /**
     * 获取指定应用的开启的支付渠道编码列表
     *
     * @param appId 支付应用 Id
     * @return 渠道列表
     */
    List<PayChannelDO> getEnableChannelList(Long appId);

    /**
     * 根据条件获取支付渠道
     *
     * @param appId 支付应用 Id
     * @param code  支付渠道编码
     * @return 支付渠道
     */
    PayChannelDO getChannelByAppIdAndCode(Long appId, String code);

    /**
     * 根据支付应用 ID 集合，获得支付渠道列表
     *
     * @param appIds 支付应用 Id 集合
     * @return 支付渠道列表
     */
    List<PayChannelDO> getChannelListByAppIds(Collection<Long> appIds);

    /**
     * 获取指定支付渠道 Id 的支付客户端
     *
     * @param channelId 支付渠道 Id
     * @return 支付客户端
     */
    PayClient getPayClient(Long channelId);

    /**
     * 校验支付渠道的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param id 支付渠道 Id
     * @return 支付渠道信息
     */
    PayChannelDO validPayChannel(Long id);

    /**
     * 校验支付渠道的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param appId 支付应用 Id
     * @param code  支付渠道编码
     * @return 支付渠道
     */
    PayChannelDO validPayChannel(Long appId, String code);
}
