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
@TableName("crm_product")
@EqualsAndHashCode(callSuper = true)
public class CrmProductDO extends BaseDO {

    /**
     * CRM 产品 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 产品名称
     */
    @TableField("name")
    private String name;

    /**
     * 产品编码
     */
    @TableField("no")
    private String no;

    /**
     * 单位
     */
    @TableField("unit")
    private Integer unit;

    /**
     * 价格，单位：元
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 产品分类 Id
     */
    @TableField("category_id")
    private Long categoryId;

    /**
     * 产品描述
     */
    @TableField("description")
    private String description;

    /**
     * 负责人的用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;
}
