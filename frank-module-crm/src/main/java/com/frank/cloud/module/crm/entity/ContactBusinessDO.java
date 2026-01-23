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
@TableName("crm_contact_business")
@EqualsAndHashCode(callSuper = true)
public class ContactBusinessDO extends BaseDO {

    /**
     * CRM 联系人商机关联表 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 联系人 Id
     */
    @TableField("contact_id")
    private Integer contactId;

    /**
     * 商机 Id
     */
    @TableField("business_id")
    private Integer businessId;
}
