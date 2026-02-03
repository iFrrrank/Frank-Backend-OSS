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

@Data
@ToString
@Accessors(chain = true)
@TableName("erp_finance_payment_item")
@EqualsAndHashCode(callSuper = true)
public class ErpFinancePaymentItemDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 付款单 Id
     */
    @TableField("payment_id")
    private Long paymentId;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 业务 Id
     */
    @TableField("biz_id")
    private Long bizId;

    /**
     * 业务单号
     */
    @TableField("biz_no")
    private String bizNo;

    /**
     * 应付欠款，单位：分
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 已付欠款，单位：分
     */
    @TableField("paid_price")
    private BigDecimal paidPrice;

    /**
     * 本次付款，单位：分
     */
    @TableField("payment_price")
    private BigDecimal paymentPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
