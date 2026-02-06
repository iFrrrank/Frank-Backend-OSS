package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderItemsDO;
import com.frank.cloud.module.erp.mapper.ErpPurchaseOrderItemsMapper;
import com.frank.cloud.module.erp.mapper.ErpPurchaseOrderMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpAccountService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpPurchaseOrderService;
import com.frank.cloud.module.erp.service.ErpSupplierService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_ORDER_ITEM_IN_FAIL_PRODUCT_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_ORDER_NOT_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_ORDER_NOT_EXISTS;

@Service
public class ErpPurchaseOrderServiceImpl implements ErpPurchaseOrderService {

    @Resource
    private ErpPurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private ErpPurchaseOrderItemsMapper purchaseOrderItemsMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpSupplierService supplierService;

    @Resource
    private ErpAccountService accountService;

    /**
     * 校验采购订单是否已经通过审核
     *
     * @param id 采购订单 Id
     * @return 采购订单
     */
    @Override
    public ErpPurchaseOrderDO validatePurchaseOrder(Long id) {
        ErpPurchaseOrderDO purchaseOrder = validatePurchaseOrderExists(id);
        if (ObjectUtil.notEqual(purchaseOrder.getStatus(), ErpAuditStatusEnum.APPROVE.getStatus())) {
            throw exception(PURCHASE_ORDER_NOT_APPROVE);
        }
        return purchaseOrder;
    }

    /**
     * 更新采购订单的入库数量
     *
     * @param id         采购订单 Id
     * @param inCountMap 入库数量 Map：key 采购订单项 Id；value 入库数量
     */
    @Override
    public void updatePurchaseOrderInCount(Long id, Map<Long, BigDecimal> inCountMap) {
        List<ErpPurchaseOrderItemsDO> orderItems = purchaseOrderItemsMapper.selectListByOrderId(id);
        // 1. 更新每个采购订单项
        orderItems.forEach(item -> {
            BigDecimal inCount = inCountMap.getOrDefault(item.getId(), BigDecimal.ZERO);
            if (item.getInCount().equals(inCount)) {
                return;
            }
            if (inCount.compareTo(item.getCount()) > 0) {
                throw exception(PURCHASE_ORDER_ITEM_IN_FAIL_PRODUCT_EXCEED, productService.getProduct(item.getProductId()).getName(), item.getCount());
            }
            purchaseOrderItemsMapper.updateById(new ErpPurchaseOrderItemsDO().setId(item.getId()).setInCount(inCount));
        });
        // 2. 更新采购订单
        BigDecimal totalInCount = getSumValue(inCountMap.values(), value -> value, BigDecimal::add, BigDecimal.ZERO);
        purchaseOrderMapper.updateById(new ErpPurchaseOrderDO().setId(id).setInCount(totalInCount));
    }

    /**
     * 校验采购订单是否存在
     *
     * @param id 采购订单 Id
     * @return 采购订单
     */
    private ErpPurchaseOrderDO validatePurchaseOrderExists(Long id) {
        ErpPurchaseOrderDO purchaseOrder = purchaseOrderMapper.selectById(id);
        if (purchaseOrder == null) {
            throw exception(PURCHASE_ORDER_NOT_EXISTS);
        }
        return purchaseOrder;
    }
}
