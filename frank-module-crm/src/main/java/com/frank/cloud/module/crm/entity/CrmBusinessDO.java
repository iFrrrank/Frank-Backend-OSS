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
@TableName("crm_business")
@EqualsAndHashCode(callSuper = true)
public class CrmBusinessDO extends BaseDO {

    /**
     * CRM 商机 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商机名称
     */
    @TableField("name")
    private String name;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 跟进状态
     */
    @TableField("follow_up_status")
    private Boolean followUpStatus;

    /**
     * 最后跟进时间
     */
    @TableField("contact_last_time")
    private LocalDateTime contactLastTime;

    /**
     * 下次联系时间
     */
    @TableField("contact_next_time")
    private LocalDateTime contactNextTime;

    /**
     * 负责人的用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 商机状态类型 Id
     */
    @TableField("status_type_id")
    private Long statusTypeId;

    /**
     * 商机状态 Id
     */
    @TableField("status_id")
    private Long statusId;

    /**
     * 结束状态，1：赢单；2：输单；3：无效
     */
    @TableField("end_status")
    private Integer endStatus;

    /**
     * 预计成交日期
     */
    @TableField("deal_time")
    private Date dealTime;

    /**
     * 产品总金额，单位：元
     */
    @TableField("total_product_price")
    private BigDecimal totalProductPrice;

    /**
     * 整单折扣，百分比
     */
    @TableField("discount_percent")
    private BigDecimal discountPercent;

    /**
     * 商机总金额，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 结束时的备注
     */
    @TableField("end_remark")
    private String endRemark;
}
