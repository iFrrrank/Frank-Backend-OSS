package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.trade.entity.TradeConfigDO;
import com.frank.cloud.module.trade.mapper.TradeConfigMapper;
import com.frank.cloud.module.trade.service.TradeConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TradeConfigServiceImpl implements TradeConfigService {

    @Resource
    private TradeConfigMapper tradeConfigMapper;

    /**
     * 获取交易中心配置
     *
     * @return 交易中心配置
     */
    @Override
    public TradeConfigDO getTradeConfig() {
        List<TradeConfigDO> list = tradeConfigMapper.selectList();
        return CollectionUtils.getFirst(list);
    }
}
