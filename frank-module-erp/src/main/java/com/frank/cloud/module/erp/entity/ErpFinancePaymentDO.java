package com.frank.cloud.module.erp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("erp_finance_payment")
@EqualsAndHashCode(callSuper = true)
public class ErpFinancePaymentDO extends BaseDO {

    /**
     * 编号
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 付款单号
     */
    @TableField("no")
    private String no;

    /**
     * 付款状态
     * 枚举 {@link ErpAuditStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 付款时间
     */
    @TableField("payment_time")
    private LocalDateTime paymentTime;

    /**
     * 财务人员 Id
     * 关联 AdminUserDO 的 id 字段
     */
    @TableField("finance_user_id")
    private Long financeUserId;

    /**
     * 供应商 Id
     * 关联 {@link ErpSupplierDO#getId()}
     */
    @TableField("supplier_id")
    private Long supplierId;

    /**
     * 付款账户 Id
     * 关联 {@link ErpAccountDO#getId()}
     */
    @TableField("account_id")
    private Long accountId;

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
     * 实付金额，单位：分
     * paymentPrice = totalPrice - discountPrice
     */
    @TableField("payment_price")
    private BigDecimal paymentPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
