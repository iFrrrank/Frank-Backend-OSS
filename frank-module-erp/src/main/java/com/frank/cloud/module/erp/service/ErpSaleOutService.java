package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpSaleOutDO;

import java.math.BigDecimal;

public interface ErpSaleOutService {

    /**
     * 更新销售出库的收款金额
     *
     * @param id           销售出库 Id
     * @param receiptPrice 收款金额
     */
    void updateSaleInReceiptPrice(Long id, BigDecimal receiptPrice);

    /**
     * 校验销售出库，已经审核通过
     *
     * @param id 销售出库 Id
     * @return 销售出库
     */
    ErpSaleOutDO validateSaleOut(Long id);
}
