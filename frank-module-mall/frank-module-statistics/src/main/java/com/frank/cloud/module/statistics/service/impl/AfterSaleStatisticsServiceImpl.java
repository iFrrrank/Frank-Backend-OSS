package com.frank.cloud.module.statistics.service.impl;

import com.frank.cloud.module.enums.AfterSaleStatusEnum;
import com.frank.cloud.module.statistics.mapper.AfterSaleStatisticsMapper;
import com.frank.cloud.module.statistics.service.AfterSaleStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AfterSaleStatisticsServiceImpl implements AfterSaleStatisticsService {

    @Resource
    private AfterSaleStatisticsMapper afterSaleStatisticsMapper;

    /**
     * 获取指定状态的售后订单数量
     *
     * @param afterSaleStatus 售后状态
     * @return 售后订单数量
     */
    @Override
    public Long getCountByStatus(AfterSaleStatusEnum afterSaleStatus) {
        return afterSaleStatisticsMapper.selectCountByStatus(afterSaleStatus.getStatus());
    }
}
