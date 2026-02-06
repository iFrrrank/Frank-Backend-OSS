package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.bo.ErpStockRecordCreateReqBO;

import javax.validation.Valid;

public interface ErpStockRecordService {

    /**
     * 创建库存明细
     *
     * @param createReqBO 创建库存明细请求
     */
    void createStockRecord(@Valid ErpStockRecordCreateReqBO createReqBO);
}
