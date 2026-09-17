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
@TableName("erp_sale_out")
@EqualsAndHashCode(callSuper = true)
public class ErpSaleOutDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 销售出库 Id
     */
    @TableField("no")
    private String no;

    /**
     * 出库状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 出库时间
     */
    @TableField("out_time")
    private LocalDateTime outTime;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 结算账户 Id
     */
    @TableField("account_id")
    private Long accountId;

    /**
     * 销售用户 Id
     */
    @TableField("sale_user_id")
    private Long saleUserId;

    /**
     * 销售订单编号
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 销售订单号
     */
    @TableField("order_no")
    private String orderNo;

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
     * 其它金额，单位：元
     */
    @TableField("other_price")
    private BigDecimal otherPrice;

    /**
     * 已收款金额，单位：元
     */
    @TableField("receipt_price")
    private BigDecimal receiptPrice;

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
}
