package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.TradeConfigDO;
import com.frank.cloud.module.trade.entity.vo.TradeConfigSaveReqVO;

import javax.validation.Valid;

public interface TradeConfigService {

    /**
     * 获取交易中心配置
     *
     * @return 交易中心配置
     */
    TradeConfigDO getTradeConfig();

    /**
     * 更新交易中心配置
     *
     * @param updateReqVO 更新交易中心配置请求
     */
    void saveTradeConfig(@Valid TradeConfigSaveReqVO updateReqVO);
}
