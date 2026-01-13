package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.entity.bo.AfterSaleLogCreateReqBO;

import java.util.List;

public interface AfterSaleLogService {

    /**
     * 创建售后日志
     *
     * @param createReqBO 日志记录请求
     */
    void createAfterSaleLog(AfterSaleLogCreateReqBO createReqBO);

    /**
     * 获取售后日志
     *
     * @param afterSaleId 售后日志 Id
     * @return 售后日志
     */
    List<AfterSaleLogDO> getAfterSaleLogList(Long afterSaleId);
}
