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
@TableName("erp_stock")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class ErpStockDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 产品 Id
     */
    @TableField("product_id")
    private Long productId;

    /**
     * 仓库 Id
     */
    @TableField("warehouse_id")
    private Long warehouseId;

    /**
     * 库存数量
     */
    @TableField("count")
    private BigDecimal count;
}
