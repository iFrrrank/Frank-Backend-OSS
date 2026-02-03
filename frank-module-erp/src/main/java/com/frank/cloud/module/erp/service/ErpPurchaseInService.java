package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpPurchaseInDO;

import java.math.BigDecimal;

public interface ErpPurchaseInService {

    /**
     * 校验采购入库，已经审核通过
     *
     * @param id 采购 Id
     * @return 采购入库
     */
    ErpPurchaseInDO validatePurchaseIn(Long id);

    /**
     * 更新采购入库的付款金额
     *
     * @param id           采购入库 Id
     * @param paymentPrice 付款金额
     */
    void updatePurchaseInPaymentPrice(Long id, BigDecimal paymentPrice);
}
