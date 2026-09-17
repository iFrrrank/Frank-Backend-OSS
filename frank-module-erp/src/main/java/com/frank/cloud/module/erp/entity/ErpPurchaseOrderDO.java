package com.frank.cloud.module.erp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("erp_purchase_order")
@EqualsAndHashCode(callSuper = true)
public class ErpPurchaseOrderDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 采购单 Id
     */
    @TableField("no")
    private String no;

    /**
     * 采购状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 采购时间
     */
    @TableField("order_time")
    private LocalDateTime orderTime;

    /**
     * 供应商 Id
     */
    @TableField("supplier_id")
    private Long supplierId;

    /**
     * 结算账户 Id
     */
    @TableField("account_id")
    private Long accountId;

    /**
     * 合计数量
     */
    @TableField("total_count")
    private BigDecimal totalCount;

    /**
     * 合计价格，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 合计产品价格，单位：元
     */
    @TableField("total_product_price")
    private BigDecimal totalProductPrice;

    /**
     * 合计税额，单位：元
     */
    @TableField("total_tax_price")
    private BigDecimal totalTaxPrice;

    /**
     * 优惠率，百分比
     */
    @TableField("discount_percent")
    private BigDecimal discountPercent;

    /**
     * 优惠金额，单位：元
     */
    @TableField("discount_price")
    private BigDecimal discountPrice;

    /**
     * 定金金额，单位：元
     */
    @TableField("deposit_price")
    private BigDecimal depositPrice;

    /**
     * 附件地址
     */
    @TableField("file_url")
    private String fileUrl;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 采购入库数量
     */
    @TableField("in_count")
    private BigDecimal inCount;

    /**
     * 采购退货数量
     */
    @TableField("return_count")
    private BigDecimal returnCount;
}
