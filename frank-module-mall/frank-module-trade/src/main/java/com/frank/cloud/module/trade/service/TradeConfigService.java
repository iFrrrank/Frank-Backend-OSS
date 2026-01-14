package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.TradeConfigDO;

public interface TradeConfigService {

    /**
     * 获取交易中心配置
     *
     * @return 交易中心配置
     */
    TradeConfigDO getTradeConfig();
}
