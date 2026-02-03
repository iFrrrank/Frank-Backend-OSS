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
@TableName("erp_finance_receipt_item")
@EqualsAndHashCode(callSuper = true)
public class ErpFinanceReceiptItemDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 收款单 Id
     */
    @TableField("receipt_id")
    private Long receiptId;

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
     * 应收金额，单位：分
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 已收金额，单位：分
     */
    @TableField("receipted_price")
    private BigDecimal receiptedPrice;

    /**
     * 本次收款，单位：分
     */
    @TableField("receipt_price")
    private BigDecimal receiptPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
