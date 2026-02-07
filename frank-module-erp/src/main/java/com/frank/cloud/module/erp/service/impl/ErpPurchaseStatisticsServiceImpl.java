package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.module.erp.mapper.ErpPurchaseStatisticsMapper;
import com.frank.cloud.module.erp.service.ErpPurchaseStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ErpPurchaseStatisticsServiceImpl implements ErpPurchaseStatisticsService {

    @Resource
    private ErpPurchaseStatisticsMapper purchaseStatisticsMapper;

    /**
     * 获取采购金额
     * 计算逻辑：采购出库的金额 - 采购退货的金额
     *
     * @param beginTime >= 开始时间
     * @param endTime   < 结束时间
     * @return 采购金额
     */
    @Override
    public BigDecimal getPurchasePrice(LocalDateTime beginTime, LocalDateTime endTime) {
        return purchaseStatisticsMapper.getPurchasePrice(beginTime, endTime);
    }
}
