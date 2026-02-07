package com.frank.cloud.module.erp.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ErpPurchaseStatisticsService {

    /**
     * 获取采购金额
     * 计算逻辑：采购出库的金额 - 采购退货的金额
     *
     * @param beginTime >= 开始时间
     * @param endTime   < 结束时间
     * @return 采购金额
     */
    BigDecimal getPurchasePrice(LocalDateTime beginTime, LocalDateTime endTime);
}
