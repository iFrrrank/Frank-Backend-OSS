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
@TableName("product_property")
@EqualsAndHashCode(callSuper = true)
public class ProductPropertyDO extends BaseDO {

    /**
     * SPU 单规格时，默认属性 Id
     */
    public static final Long ID_DEFAULT = 0L;

    /**
     * SPU 单规格时，默认属性名字
     */
    public static final String NAME_DEFAULT = "默认";

    /**
     * 商品属性项 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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
