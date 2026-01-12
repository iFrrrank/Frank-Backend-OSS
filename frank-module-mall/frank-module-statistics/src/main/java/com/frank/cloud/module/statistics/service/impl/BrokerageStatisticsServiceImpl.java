package com.frank.cloud.module.statistics.service.impl;

import com.frank.cloud.module.enums.BrokerageWithdrawStatusEnum;
import com.frank.cloud.module.statistics.mapper.BrokerageStatisticsMapper;
import com.frank.cloud.module.statistics.service.BrokerageStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class BrokerageStatisticsServiceImpl implements BrokerageStatisticsService {

    @Resource
    private BrokerageStatisticsMapper brokerageStatisticsMapper;

    /**
     * 获取指定状态的提现记录数量
     *
     * @param brokerageWithdrawStatus 提现记录状态
     * @return 提现记录数量
     */
    @Override
    public Long getWithdrawCountByStatus(BrokerageWithdrawStatusEnum brokerageWithdrawStatus) {
        return brokerageStatisticsMapper.selectWithdrawCountByStatus(brokerageWithdrawStatus.getStatus());
    }
}
