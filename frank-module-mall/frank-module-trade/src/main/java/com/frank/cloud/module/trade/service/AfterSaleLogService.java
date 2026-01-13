package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.AfterSaleLogDO;

import java.util.List;

public interface AfterSaleLogService {

    /**
     * 获取售后日志
     *
     * @param afterSaleId 售后日志 Id
     * @return 售后日志
     */
    List<AfterSaleLogDO> getAfterSaleLogList(Long afterSaleId);
}
