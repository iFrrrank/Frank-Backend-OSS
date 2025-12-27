package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundRespDTO;
import com.frank.cloud.module.pay.mapper.PayRefundMapper;
import com.frank.cloud.module.pay.service.PayChannelService;
import com.frank.cloud.module.pay.service.PayRefundService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PayRefundServiceImpl implements PayRefundService {

    @Resource
    private PayRefundMapper refundMapper;

    @Resource
    private PayChannelService channelService;

    /**
     * 获取指定支付应用的退款数量
     *
     * @param appId 支付应用 Id
     * @return 退款数量
     */
    @Override
    public Long getRefundCountByAppId(Long appId) {
        return refundMapper.selectCountByAppId(appId);
    }

    /**
     * 支付渠道的退款通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    @Override
    public void notifyRefund(Long channelId, PayRefundRespDTO notify) {
        // 校验支付渠道是否有效
        PayChannelDO channel = channelService.validPayChannel(channelId);
        // TODO: 更新退款订单
        // TenantUtils.execute(channel.getTenantId(), () -> getSelf().notifyRefund(channel, notify));
    }

    /**
     * 获取退款订单
     *
     * @param id 订单号
     * @return 退款订单
     */
    @Override
    public PayRefundDO getRefund(Long id) {
        return refundMapper.selectById(id);
    }

    /**
     * 获取退款订单
     *
     * @param no 外部退款单号
     * @return 退款订单
     */
    @Override
    public PayRefundDO getRefundByNo(String no) {
        return refundMapper.selectByNo(no);
    }
}
