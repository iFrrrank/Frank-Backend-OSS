package com.frank.cloud.module.crm.entity;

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
@TableName("crm_receivable")
@EqualsAndHashCode(callSuper = true)
public class CrmReceivableDO extends BaseDO {

    /**
     * CRM 回款 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 回款 Id
     */
    @TableField("no")
    private String no;

    /**
     * 回款计划 Id
     */
    @TableField("plan_id")
    private Long planId;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 合同 Id
     */
    @TableField("contract_id")
    private Long contractId;

    /**
     * 负责人的用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 审批状态
     */
    @TableField("audit_status")
    private Integer auditStatus;

    /**
     * 工作流 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 回款日期
     */
    @TableField("return_time")
    private LocalDateTime returnTime;

    /**
     * 回款方式
     */
    @TableField("return_type")
    private Integer returnType;

    /**
     * 回款金额
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
