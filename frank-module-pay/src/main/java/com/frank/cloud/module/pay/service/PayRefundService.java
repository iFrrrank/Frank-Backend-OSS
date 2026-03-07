package com.frank.cloud.module.pay.service;

import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundRespDTO;

public interface PayRefundService {

    /**
     * 创建退款申请
     *
     * @param reqDTO 退款申请请求
     * @return 退款单号
     */
    Long createRefund(PayRefundCreateReqDTO reqDTO);

    /**
     * 获取指定支付应用的退款数量
     *
     * @param appId 支付应用 Id
     * @return 退款数量
     */
    Long getRefundCountByAppId(Long appId);

    /**
     * 支付渠道的退款通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    void notifyRefund(Long channelId, PayRefundRespDTO notify);

    /**
     * 获取退款订单
     *
     * @param id 订单号
     * @return 退款订单
     */
    PayRefundDO getRefund(Long id);

    /**
     * 获取退款订单
     *
     * @param no 外部退款单号
     * @return 退款订单
     */
    PayRefundDO getRefundByNo(String no);
}
