package com.frank.cloud.module.erp.entity;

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
@TableName("erp_product")
@EqualsAndHashCode(callSuper = true)
public class ErpProductDO extends BaseDO {

    /**
     * 产品 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 产品名称
     */
    @TableField("name")
    private String name;

    /**
     * 产品条码
     */
    @TableField("bar_code")
    private String barCode;

    /**
     * 产品分类编号
     */
    @TableField("category_id")
    private Long categoryId;

    /**
     * 单位 Id
     */
    @TableField("unit_id")
    private Long unitId;

    /**
     * 产品状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 产品规格
     */
    @TableField("standard")
    private String standard;

    /**
     * 产品备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 保质期天数
     */
    @TableField("expiry_day")
    private Integer expiryDay;

    /**
     * 基础重量（kg）
     */
    @TableField("weight")
    private BigDecimal weight;

    /**
     * 采购价格，单位：元
     */
    @TableField("purchase_price")
    private BigDecimal purchasePrice;

    /**
     * 销售价格，单位：元
     */
    @TableField("sale_price")
    private BigDecimal salePrice;

    /**
     * 最低价格，单位：元
     */
    @TableField("min_price")
    private BigDecimal minPrice;
}
