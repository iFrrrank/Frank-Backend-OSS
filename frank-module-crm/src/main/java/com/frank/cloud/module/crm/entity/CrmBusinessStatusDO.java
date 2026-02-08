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

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_business_status")
@EqualsAndHashCode(callSuper = true)
public class CrmBusinessStatusDO extends BaseDO {

    /**
     * CRM 商机状态 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 状态类型 Id
     */
    @TableField("type_id")
    private Long typeId;

    /**
     * 状态类型名
     */
    @TableField("name")
    private String name;

    /**
     * 赢单率
     */
    @TableField("percent")
    private BigDecimal percent;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;
}
