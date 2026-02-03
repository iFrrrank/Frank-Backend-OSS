package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.erp.entity.ErpSaleOutDO;
import com.frank.cloud.module.erp.mapper.ErpSaleOutItemsMapper;
import com.frank.cloud.module.erp.mapper.ErpSaleOutMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpAccountService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpSaleOrderService;
import com.frank.cloud.module.erp.service.ErpSaleOutService;
import com.frank.cloud.module.erp.service.ErpStockRecordService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALE_OUT_FAIL_RECEIPT_PRICE_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALE_OUT_NOT_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALE_OUT_NOT_EXISTS;

@Service
public class ErpSaleOutServiceImpl implements ErpSaleOutService {

    @Resource
    private ErpSaleOutMapper saleOutMapper;

    @Resource
    private ErpSaleOutItemsMapper saleOutItemsMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;

    @Resource
    @Lazy
    private ErpSaleOrderService saleOrderService;

    @Resource
    private ErpAccountService accountService;

    @Resource
    private ErpStockRecordService stockRecordService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 更新销售出库的收款金额
     *
     * @param id           销售出库 Id
     * @param receiptPrice 收款金额
     */
    @Override
    public void updateSaleInReceiptPrice(Long id, BigDecimal receiptPrice) {
        ErpSaleOutDO saleOut = saleOutMapper.selectById(id);
        if (saleOut.getReceiptPrice().equals(receiptPrice)) {
            return;
        }
        if (receiptPrice.compareTo(saleOut.getTotalPrice()) > 0) {
            throw exception(SALE_OUT_FAIL_RECEIPT_PRICE_EXCEED, receiptPrice, saleOut.getTotalPrice());
        }
        saleOutMapper.updateById(new ErpSaleOutDO().setId(id).setReceiptPrice(receiptPrice));
    }

    /**
     * 校验销售出库，已经审核通过
     *
     * @param id 销售出库 Id
     * @return 销售出库
     */
    @Override
    public ErpSaleOutDO validateSaleOut(Long id) {
        ErpSaleOutDO saleOut = validateSaleOutExists(id);
        if (ObjectUtil.notEqual(saleOut.getStatus(), ErpAuditStatusEnum.APPROVE.getStatus())) {
            throw exception(SALE_OUT_NOT_APPROVE);
        }
        return saleOut;
    }

    /**
     * 校验销售出库是否存在
     *
     * @param id 销售出库 Id
     * @return 销售出库
     */
    private ErpSaleOutDO validateSaleOutExists(Long id) {
        ErpSaleOutDO saleOut = saleOutMapper.selectById(id);
        if (saleOut == null) {
            throw exception(SALE_OUT_NOT_EXISTS);
        }
        return saleOut;
    }
}
