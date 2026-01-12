package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.enums.AfterSaleStatusEnum;

public interface AfterSaleStatisticsService {

    /**
     * 获取指定状态的售后订单数量
     *
     * @param afterSaleStatus 售后状态
     * @return 售后订单数量
     */
    Long getCountByStatus(AfterSaleStatusEnum afterSaleStatus);
}
