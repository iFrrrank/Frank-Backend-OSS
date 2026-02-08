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
import java.util.Date;

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_receivable_plan")
@EqualsAndHashCode(callSuper = true)
public class CrmReceivablePlanDO extends BaseDO {

    /**
     * CRM 回款计划 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 期数
     */
    @TableField("period")
    private Integer period;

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
     * 负责人 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 回款 Id
     */
    @TableField("receivable_id")
    private Long receivableId;

    /**
     * 计划回款日期
     */
    @TableField("return_time")
    private Date returnTime;

    /**
     * 计划还款方式
     */
    @TableField("return_type")
    private Integer returnType;

    /**
     * 计划回款金额
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 提前几天提醒
     */
    @TableField("remind_days")
    private Long remindDays;

    /**
     * 提醒日期
     */
    @TableField("remind_time")
    private LocalDateTime remindTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
