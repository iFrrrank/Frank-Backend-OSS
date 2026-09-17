package com.frank.cloud.module.crm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("crm_contract")
@EqualsAndHashCode(callSuper = true)
public class CrmContractDO extends BaseDO {

    /**
     * CRM 合同 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合同名称
     */
    @TableField("name")
    private String name;

    /**
     * 合同 Id
     */
    @TableField("no")
    private String no;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 商机 Id
     */
    @TableField("business_id")
    private Long businessId;

    /**
     * 最后跟进时间
     */
    @TableField("contact_last_time")
    private LocalDateTime contactLastTime;

    /**
     * 负责人的用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 工作流 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 审批状态
     */
    @TableField("audit_status")
    private Integer auditStatus;

    /**
     * 下单日期
     */
    @TableField("order_date")
    private LocalDateTime orderDate;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 产品总金额
     */
    @TableField("total_product_price")
    private BigDecimal totalProductPrice;

    /**
     * 整单折扣
     */
    @TableField("discount_percent")
    private BigDecimal discountPercent;

    /**
     * 合同总金额
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 联系人 Id
     */
    @TableField("sign_contact_id")
    private Long signContactId;

    /**
     * 公司签约人
     */
    @TableField("sign_user_id")
    private Long signUserId;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
