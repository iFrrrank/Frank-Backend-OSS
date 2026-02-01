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
@TableName("erp_purchase_return_items")
@EqualsAndHashCode(callSuper = true)
public class ErpPurchaseReturnItemsDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 采购退货 Id
     */
    @TableField("return_id")
    private Long returnId;

    /**
     * 采购订单项 Id
     */
    @TableField("order_item_id")
    private Long orderItemId;

    /**
     * 仓库 Id
     */
    @TableField("warehouse_id")
    private Long warehouseId;

    /**
     * 产品 Id
     */
    @TableField("product_id")
    private Long productId;

    /**
     * 产品单位 Id
     */
    @TableField("product_unit_id")
    private Long productUnitId;

    /**
     * 产品单价
     */
    @TableField("product_price")
    private BigDecimal productPrice;

    /**
     * 数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 总价
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 税率，百分比
     */
    @TableField("tax_percent")
    private BigDecimal taxPercent;

    /**
     * 税额，单位：元
     */
    @TableField("tax_price")
    private BigDecimal taxPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
