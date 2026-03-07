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
@TableName("product_category")
@EqualsAndHashCode(callSuper = true)
public class ProductCategoryDO extends BaseDO {

    /**
     * 父分类 Id
     */
    public static final Long PARENT_ID_NULL = 0L;

    /**
     * 限定分类层级
     */
    public static final int CATEGORY_LEVEL = 2;

    /**
     * 商品分类 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 父分类 Id
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 分类名称
     */
    @TableField("name")
    private String name;

    /**
     * 移动端分类图
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 分类排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;
}
