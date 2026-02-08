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

@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("crm_customer_pool_config")
public class CrmCustomerPoolConfigDO extends BaseDO {

    /**
     * CRM 客户公海配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 是否启用客户公海
     */
    @TableField("enabled")
    private Boolean enabled;

    /**
     * 未跟进放入公海天数
     */
    @TableField("contact_expire_days")
    private Integer contactExpireDays;

    /**
     * 未成交放入公海天数
     */
    @TableField("deal_expire_days")
    private Integer dealExpireDays;

    /**
     * 是否开启提前提醒
     */
    @TableField("notify_enabled")
    private Boolean notifyEnabled;

    /**
     * 提前提醒天数
     */
    @TableField("notify_days")
    private Integer notifyDays;
}
