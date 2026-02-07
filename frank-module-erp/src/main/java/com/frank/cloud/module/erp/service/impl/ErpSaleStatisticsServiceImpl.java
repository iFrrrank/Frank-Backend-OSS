package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.module.erp.mapper.ErpSaleStatisticsMapper;
import com.frank.cloud.module.erp.service.ErpSaleStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ErpSaleStatisticsServiceImpl implements ErpSaleStatisticsService {

    @Resource
    private ErpSaleStatisticsMapper saleStatisticsMapper;

    /**
     * 获取销售金额
     * 计算逻辑：销售出库的金额 - 销售退货的金额
     *
     * @param beginTime >= 开始时间
     * @param endTime   < 结束时间
     * @return 销售金额
     */
    @Override
    public BigDecimal getSalePrice(LocalDateTime beginTime, LocalDateTime endTime) {
        return saleStatisticsMapper.getSalePrice(beginTime, endTime);
    }
}
