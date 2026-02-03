package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpSaleReturnDO;

import java.math.BigDecimal;

public interface ErpSaleReturnService {

    /**
     * 更新销售退货的退款金额
     *
     * @param id          销售退货 Id
     * @param refundPrice 退款金额
     */
    void updateSaleReturnRefundPrice(Long id, BigDecimal refundPrice);

    /**
     * 校验销售退货，已经审核通过
     *
     * @param id 销售退货 Id
     * @return 销售退货
     */
    ErpSaleReturnDO validateSaleReturn(Long id);
}
