package com.frank.cloud.module.erp.redis;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.frank.cloud.module.erp.entity.ErpFinancePaymentDO;
import com.frank.cloud.module.erp.entity.ErpFinanceReceiptDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseInDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderDO;
import com.frank.cloud.module.erp.entity.ErpPurchaseReturnDO;
import com.frank.cloud.module.erp.entity.ErpSaleOrderDO;
import com.frank.cloud.module.erp.entity.ErpSaleOutDO;
import com.frank.cloud.module.erp.entity.ErpSaleReturnDO;
import com.frank.cloud.module.erp.entity.ErpStockCheckDO;
import com.frank.cloud.module.erp.entity.ErpStockInDO;
import com.frank.cloud.module.erp.entity.ErpStockMoveDO;
import com.frank.cloud.module.erp.entity.ErpStockOutDO;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Erp 订单序号的 Redis DAO
 */
@Repository
public class ErpNoRedisDAO {

    /**
     * 其它入库 {@link ErpStockInDO}
     */
    public static final String STOCK_IN_NO_PREFIX = "QTRK";

    /**
     * 其它出库 {@link ErpStockOutDO}
     */
    public static final String STOCK_OUT_NO_PREFIX = "QCKD";

    /**
     * 库存调拨 {@link ErpStockMoveDO}
     */
    public static final String STOCK_MOVE_NO_PREFIX = "QCDB";

    /**
     * 库存盘点 {@link ErpStockCheckDO}
     */
    public static final String STOCK_CHECK_NO_PREFIX = "QCPD";

    /**
     * 销售订单 {@link ErpSaleOrderDO}
     */
    public static final String SALE_ORDER_NO_PREFIX = "XSDD";

    /**
     * 销售出库 {@link ErpSaleOutDO}
     */
    public static final String SALE_OUT_NO_PREFIX = "XSCK";

    /**
     * 销售退货 {@link ErpSaleReturnDO}
     */
    public static final String SALE_RETURN_NO_PREFIX = "XSTH";

    /**
     * 采购订单 {@link ErpPurchaseOrderDO}
     */
    public static final String PURCHASE_ORDER_NO_PREFIX = "CGDD";

    /**
     * 采购入库 {@link ErpPurchaseInDO}
     */
    public static final String PURCHASE_IN_NO_PREFIX = "CGRK";

    /**
     * 采购退货 {@link ErpPurchaseReturnDO}
     */
    public static final String PURCHASE_RETURN_NO_PREFIX = "CGTH";

    /**
     * 付款单 {@link ErpFinancePaymentDO}
     */
    public static final String FINANCE_PAYMENT_NO_PREFIX = "FKD";

    /**
     * 收款单 {@link ErpFinanceReceiptDO}
     */
    public static final String FINANCE_RECEIPT_NO_PREFIX = "SKD";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 生成序号，使用当前日期，格式为 {PREFIX} + yyyyMMdd + 6 位自增
     * 例如说：QTRK 202109 000001（没有中间空格）
     *
     * @param prefix 前缀
     * @return 序号
     */
    public String generate(String prefix) {
        // 递增序号
        String noPrefix = prefix + DateUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        String key = RedisKeyConstants.NO + noPrefix;
        Long no = stringRedisTemplate.opsForValue().increment(key);
        // 设置过期时间
        stringRedisTemplate.expire(key, Duration.ofDays(1L));
        return noPrefix + String.format("%06d", no);
    }
}
