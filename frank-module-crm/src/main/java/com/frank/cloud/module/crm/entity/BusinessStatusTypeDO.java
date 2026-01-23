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
@TableName("crm_business_status_type")
public class BusinessStatusTypeDO extends BaseDO {

    /**
     * CRM 商机状态组 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 状态组名
     */
    @TableField("name")
    private String name;

    /**
     * 使用的部门 Id
     */
    @TableField("dept_ids")
    private String deptIds;
}
