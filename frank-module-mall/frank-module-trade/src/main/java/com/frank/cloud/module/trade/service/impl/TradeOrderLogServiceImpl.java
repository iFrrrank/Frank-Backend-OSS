package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.bo.TradeOrderLogCreateReqBO;
import com.frank.cloud.module.trade.entity.convert.TradeOrderLogConvert;
import com.frank.cloud.module.trade.mapper.TradeOrderLogMapper;
import com.frank.cloud.module.trade.service.TradeOrderLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class TradeOrderLogServiceImpl implements TradeOrderLogService {

    @Resource
    private TradeOrderLogMapper tradeOrderLogMapper;

    /**
     * 创建交易下单日志
     *
     * @param logDTO 日志记录
     */
    @Override
    public void createOrderLog(TradeOrderLogCreateReqBO logDTO) {
        tradeOrderLogMapper.insert(TradeOrderLogConvert.INSTANCE.convert(logDTO));
    }
}
