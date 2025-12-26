package com.frank.cloud.module.pay.service;

import com.frank.cloud.module.pay.framework.pay.core.client.dto.transfer.PayTransferRespDTO;

public interface PayTransferService {

    /**
     * 支付渠道的转账通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    void notifyTransfer(Long channelId, PayTransferRespDTO notify);
}
