package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO;
import com.frank.cloud.module.pay.mapper.PayOrderMapper;
import com.frank.cloud.module.pay.service.PayChannelService;
import com.frank.cloud.module.pay.service.PayOrderService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PayOrderServiceImpl implements PayOrderService {

    @Resource
    private PayOrderMapper orderMapper;

    @Resource
    private PayChannelService channelService;

    /**
     * 获取指定支付应用的订单数量
     *
     * @param appId 支付应用 Id
     * @return 订单数量
     */
    @Override
    public Long getOrderCountByAppId(Long appId) {
        return orderMapper.selectCountByAppId(appId);
    }

    /**
     * 通知支付单成功
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    @Override
    public void notifyOrder(Long channelId, PayOrderRespDTO notify) {
        // 校验支付渠道是否有效
        PayChannelDO channel = channelService.validPayChannel(channelId);
        // TODO: 更新支付订单为已支付
        // TenantUtils.execute(channel.getTenantId(), () -> getSelf().notifyOrder(channel, notify));
    }
}
