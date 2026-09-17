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
@TableName("erp_finance_receipt")
@EqualsAndHashCode(callSuper = true)
public class ErpFinanceReceiptDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 收款单号
     */
    @TableField("no")
    private String no;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 收款时间
     */
    @TableField("receipt_time")
    private LocalDateTime receiptTime;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 收款账户Id
     */
    @TableField("account_id")
    private Long accountId;

    /**
     * 财务人员Id
     */
    @TableField("finance_user_id")
    private Long financeUserId;

    /**
     * 合计价格，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 优惠金额，单位：元
     */
    @TableField("discount_price")
    private BigDecimal discountPrice;

    /**
     * 实收金额，单位：分
     */
    @TableField("receipt_price")
    private BigDecimal receiptPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
