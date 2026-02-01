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
@TableName("erp_stock_check_item")
@EqualsAndHashCode(callSuper = true)
public class ErpStockCheckItemDO extends BaseDO {

    /**
     * 调拨项 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 调拨 Id
     */
    @TableField("check_id")
    private Long checkId;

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
     * 盈亏数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 合计金额，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 账面数量（当前库存）
     */
    @TableField("stock_count")
    private BigDecimal stockCount;

    /**
     * 实际数量（实际库存）
     */
    @TableField("actual_count")
    private BigDecimal actualCount;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
