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
@TableName("erp_stock_move_item")
@EqualsAndHashCode(callSuper = true)
public class ErpStockMoveItemDO extends BaseDO {

    /**
     * 调拨项 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 调拨 Id
     */
    @TableField("move_id")
    private Long moveId;

    /**
     * 调出仓库 Id
     */
    @TableField("from_warehouse_id")
    private Long fromWarehouseId;

    /**
     * 调入仓库 Id
     */
    @TableField("to_warehouse_id")
    private Long toWarehouseId;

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
     * 产品数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 合计金额，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
