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

    /**
     * 获取指定用户，指定活动，指定状态的交易订单
     *
     * @param userId                用户 Id
     * @param combinationActivityId 活动 Id
     * @param status                订单状态
     * @return 交易订单
     */
    TradeOrderDO getOrderByUserIdAndStatusAndCombination(Long userId, Long combinationActivityId, Integer status);
}
