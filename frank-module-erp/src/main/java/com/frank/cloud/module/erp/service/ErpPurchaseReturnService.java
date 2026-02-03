package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpPurchaseReturnDO;

import java.math.BigDecimal;

public interface ErpPurchaseReturnService {

    /**
     * 获取采购退货
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    ErpPurchaseReturnDO getPurchaseReturn(Long id);

    /**
     * 校验采购退货，已经审核通过
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    ErpPurchaseReturnDO validatePurchaseReturn(Long id);

    /**
     * 更新采购退货的退款金额
     *
     * @param id          采购退货 Id
     * @param refundPrice 退款金额
     */
    void updatePurchaseReturnRefundPrice(Long id, BigDecimal refundPrice);
}
