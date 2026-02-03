package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.erp.entity.ErpPurchaseInDO;
import com.frank.cloud.module.erp.mapper.ErpPurchaseInItemsMapper;
import com.frank.cloud.module.erp.mapper.ErpPurchaseInMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpAccountService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpPurchaseInService;
import com.frank.cloud.module.erp.service.ErpPurchaseOrderService;
import com.frank.cloud.module.erp.service.ErpStockRecordService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_IN_FAIL_PAYMENT_PRICE_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_IN_NOT_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_IN_NOT_EXISTS;

@Service
public class ErpPurchaseInServiceImpl implements ErpPurchaseInService {

    @Resource
    private ErpPurchaseInMapper purchaseInMapper;

    @Resource
    private ErpPurchaseInItemsMapper purchaseInItemsMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;

    @Resource
    @Lazy
    private ErpPurchaseOrderService purchaseOrderService;

    @Resource
    private ErpAccountService accountService;

    @Resource
    private ErpStockRecordService stockRecordService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 校验采购入库，已经审核通过
     *
     * @param id 采购 Id
     * @return 采购入库
     */
    @Override
    public ErpPurchaseInDO validatePurchaseIn(Long id) {
        ErpPurchaseInDO purchaseIn = validatePurchaseInExists(id);
        if (ObjectUtil.notEqual(purchaseIn.getStatus(), ErpAuditStatusEnum.APPROVE.getStatus())) {
            throw exception(PURCHASE_IN_NOT_APPROVE);
        }
        return purchaseIn;
    }

    /**
     * 更新采购入库的付款金额
     *
     * @param id           采购入库 Id
     * @param paymentPrice 付款金额
     */
    @Override
    public void updatePurchaseInPaymentPrice(Long id, BigDecimal paymentPrice) {
        ErpPurchaseInDO purchaseIn = purchaseInMapper.selectById(id);
        if (purchaseIn.getPaymentPrice().equals(paymentPrice)) {
            return;
        }
        if (paymentPrice.compareTo(purchaseIn.getTotalPrice()) > 0) {
            throw exception(PURCHASE_IN_FAIL_PAYMENT_PRICE_EXCEED, paymentPrice, purchaseIn.getTotalPrice());
        }
        purchaseInMapper.updateById(new ErpPurchaseInDO().setId(id).setPaymentPrice(paymentPrice));
    }

    /**
     * 校验采购入库是否存在
     *
     * @param id 采购入库 Id
     * @return 采购入库
     */
    private ErpPurchaseInDO validatePurchaseInExists(Long id) {
        ErpPurchaseInDO purchaseIn = purchaseInMapper.selectById(id);
        if (purchaseIn == null) {
            throw exception(PURCHASE_IN_NOT_EXISTS);
        }
        return purchaseIn;
    }
}
