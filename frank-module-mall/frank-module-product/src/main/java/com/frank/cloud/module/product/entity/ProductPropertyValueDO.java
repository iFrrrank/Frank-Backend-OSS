package com.frank.cloud.module.product.entity;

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
@TableName("product_property_value")
@EqualsAndHashCode(callSuper = true)
public class ProductPropertyValueDO extends BaseDO {

    /**
     * SPU 单规格时，默认属性值 Id
     */
    public static final Long ID_DEFAULT = 0L;

    /**
     * SPU 单规格时，默认属性值名字
     */
    public static final String NAME_DEFAULT = "默认";

    /**
     * 商品属性值 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 属性项的 Id
     */
    @TableField("property_id")
    private Long propertyId;

    /**
     * 名称
     */
    @TableField("name")
    private String name;

    /**
     * 状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
