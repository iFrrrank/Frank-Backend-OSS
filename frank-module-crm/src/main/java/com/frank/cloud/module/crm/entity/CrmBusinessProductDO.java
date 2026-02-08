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
@TableName("crm_business_product")
@EqualsAndHashCode(callSuper = true)
public class CrmBusinessProductDO extends BaseDO {

    /**
     * CRM 商机产品关联表 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商机 Id
     */
    @TableField("business_id")
    private Long businessId;

    /**
     * 产品 Id
     */
    @TableField("product_id")
    private Long productId;

    /**
     * 产品单价
     */
    @TableField("product_price")
    private BigDecimal productPrice;

    /**
     * 商机价格
     */
    @TableField("business_price")
    private BigDecimal businessPrice;

    /**
     * 数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 总计价格
     */
    @TableField("total_price")
    private BigDecimal totalPrice;
}
