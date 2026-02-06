package com.frank.cloud.module.erp.service;

import com.frank.cloud.module.erp.entity.ErpPurchaseOrderDO;

import java.math.BigDecimal;
import java.util.Map;

public interface ErpPurchaseOrderService {

    /**
     * 校验采购订单是否已经通过审核
     *
     * @param id 采购订单 Id
     * @return 采购订单
     */
    ErpPurchaseOrderDO validatePurchaseOrder(Long id);

    /**
     * 更新采购订单的入库数量
     *
     * @param id         采购订单 Id
     * @param inCountMap 入库数量 Map：key 采购订单项 Id；value 入库数量
     */
    void updatePurchaseOrderInCount(Long id, Map<Long, BigDecimal> inCountMap);
}
