package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.enums.BrokerageWithdrawStatusEnum;

public interface BrokerageStatisticsService {

    /**
     * 获取指定状态的提现记录数量
     *
     * @param brokerageWithdrawStatus 提现记录状态
     * @return 提现记录数量
     */
    Long getWithdrawCountByStatus(BrokerageWithdrawStatusEnum brokerageWithdrawStatus);
}
