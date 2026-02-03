package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.erp.entity.ErpPurchaseReturnDO;
import com.frank.cloud.module.erp.mapper.ErpPurchaseReturnItemsMapper;
import com.frank.cloud.module.erp.mapper.ErpPurchaseReturnMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpAccountService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpPurchaseOrderService;
import com.frank.cloud.module.erp.service.ErpPurchaseReturnService;
import com.frank.cloud.module.erp.service.ErpStockRecordService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_RETURN_FAIL_REFUND_PRICE_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PURCHASE_RETURN_NOT_APPROVE;

@Service
public class ErpPurchaseReturnServiceImpl implements ErpPurchaseReturnService {

    @Resource
    private ErpPurchaseReturnMapper purchaseReturnMapper;

    @Resource
    private ErpPurchaseReturnItemsMapper purchaseReturnItemsMapper;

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

    /**
     * 获取采购退货
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    @Override
    public ErpPurchaseReturnDO getPurchaseReturn(Long id) {
        return purchaseReturnMapper.selectById(id);
    }

    /**
     * 校验采购退货，已经审核通过
     *
     * @param id 采购退货 Id
     * @return 采购退货
     */
    @Override
    public ErpPurchaseReturnDO validatePurchaseReturn(Long id) {
        ErpPurchaseReturnDO purchaseReturn = getPurchaseReturn(id);
        if (ObjectUtil.notEqual(purchaseReturn.getStatus(), ErpAuditStatusEnum.APPROVE.getStatus())) {
            throw exception(PURCHASE_RETURN_NOT_APPROVE);
        }
        return purchaseReturn;
    }

    /**
     * 更新采购退货的退款金额
     *
     * @param id          采购退货 Id
     * @param refundPrice 退款金额
     */
    @Override
    public void updatePurchaseReturnRefundPrice(Long id, BigDecimal refundPrice) {
        ErpPurchaseReturnDO purchaseReturn = purchaseReturnMapper.selectById(id);
        if (purchaseReturn.getRefundPrice().equals(refundPrice)) {
            return;
        }
        if (refundPrice.compareTo(purchaseReturn.getTotalPrice()) > 0) {
            throw exception(PURCHASE_RETURN_FAIL_REFUND_PRICE_EXCEED, refundPrice, purchaseReturn.getTotalPrice());
        }
        purchaseReturnMapper.updateById(new ErpPurchaseReturnDO().setId(id).setRefundPrice(refundPrice));
    }
}
