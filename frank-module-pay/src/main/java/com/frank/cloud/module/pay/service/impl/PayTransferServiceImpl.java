package com.frank.cloud.module.pay.service.impl;

import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.PayTransferDO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.transfer.PayTransferRespDTO;
import com.frank.cloud.module.pay.mapper.PayTransferMapper;
import com.frank.cloud.module.pay.service.PayChannelService;
import com.frank.cloud.module.pay.service.PayTransferService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PayTransferServiceImpl implements PayTransferService {

    @Resource
    private PayChannelService channelService;

    @Resource
    private PayTransferMapper transferMapper;

    /**
     * 支付渠道的转账通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    @Override
    public void notifyTransfer(Long channelId, PayTransferRespDTO notify) {
        // 校验渠道是否有效
        PayChannelDO channel = channelService.validPayChannel(channelId);
        // TODO: 通知转账结果给对应的业务
        // TenantUtils.execute(channel.getTenantId(), () -> getSelf().notifyTransfer(channel, notify));
    }

    /**
     * 获取转账单
     *
     * @param id 转账单 Id
     * @return 转账单
     */
    @Override
    public PayTransferDO getTransfer(Long id) {
        return transferMapper.selectById(id);
    }

    /**
     * 根据转账单号获取转账单
     *
     * @param no 转账单号
     * @return 转账单
     */
    @Override
    public PayTransferDO getTransferByNo(String no) {
        return transferMapper.selectByNo(no);
    }
}
