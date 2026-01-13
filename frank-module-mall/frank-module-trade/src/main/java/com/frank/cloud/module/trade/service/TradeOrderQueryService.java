package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;

public interface TradeOrderQueryService {

    /**
     * 获取交易订单
     *
     * @param orderId 交易订单编号
     * @return 交易订单
     */
    TradeOrderDO getOrder(Long orderId);

    /**
     * 获取交易订单项
     *
     * @param orderItemId 交易订单项 Id
     * @return 交易订单项
     */
    TradeOrderItemDO getOrderItem(Long orderItemId);
}
