package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.trade.entity.TradeConfigDO;
import com.frank.cloud.module.trade.entity.convert.TradeConfigConvert;
import com.frank.cloud.module.trade.entity.vo.TradeConfigSaveReqVO;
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

    /**
     * 更新交易中心配置
     *
     * @param updateReqVO 更新交易中心配置请求
     */
    @Override
    public void saveTradeConfig(TradeConfigSaveReqVO updateReqVO) {
        // 存在，则进行更新
        TradeConfigDO dbConfig = getTradeConfig();
        if (dbConfig != null) {
            tradeConfigMapper.updateById(TradeConfigConvert.INSTANCE.convert(updateReqVO).setId(dbConfig.getId()));
            return;
        }
        // 不存在，则进行插入
        tradeConfigMapper.insert(TradeConfigConvert.INSTANCE.convert(updateReqVO));
    }
}
