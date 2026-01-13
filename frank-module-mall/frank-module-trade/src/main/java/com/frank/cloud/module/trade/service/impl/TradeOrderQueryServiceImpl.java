package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;
import com.frank.cloud.module.trade.mapper.TradeOrderItemMapper;
import com.frank.cloud.module.trade.mapper.TradeOrderMapper;
import com.frank.cloud.module.trade.service.TradeOrderQueryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class TradeOrderQueryServiceImpl implements TradeOrderQueryService {

    @Resource
    private TradeOrderMapper tradeOrderMapper;

    @Resource
    private TradeOrderItemMapper tradeOrderItemMapper;

    /**
     * 获取交易订单
     *
     * @param orderId 交易订单编号
     * @return 交易订单
     */
    @Override
    public TradeOrderDO getOrder(Long orderId) {
        return tradeOrderMapper.selectById(orderId);
    }

    /**
     * 获取交易订单项
     *
     * @param orderItemId 交易订单项 Id
     * @return 交易订单项
     */
    @Override
    public TradeOrderItemDO getOrderItem(Long orderItemId) {
        return tradeOrderItemMapper.selectById(orderItemId);
    }
}
