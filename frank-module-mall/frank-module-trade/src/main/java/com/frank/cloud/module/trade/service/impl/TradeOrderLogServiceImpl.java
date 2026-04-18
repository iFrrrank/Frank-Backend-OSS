package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.TradeOrderLogDO;
import com.frank.cloud.module.trade.entity.bo.TradeOrderLogCreateReqBO;
import com.frank.cloud.module.trade.entity.convert.TradeOrderLogConvert;
import com.frank.cloud.module.trade.mapper.TradeOrderLogMapper;
import com.frank.cloud.module.trade.service.TradeOrderLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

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

    /**
     * 获取交易订单日志列表
     *
     * @param orderId 订单编号
     * @return 交易订单日志列表
     */
    @Override
    public List<TradeOrderLogDO> getOrderLogListByOrderId(Long orderId) {
        return tradeOrderLogMapper.selectListByOrderId(orderId);
    }
}
