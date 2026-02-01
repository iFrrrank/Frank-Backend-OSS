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
@TableName("erp_stock_record")
@EqualsAndHashCode(callSuper = true)
public class ErpStockRecordDO extends BaseDO {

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
     * 出入库数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 总库存量
     */
    @TableField("total_count")
    private BigDecimal totalCount;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Byte bizType;

    /**
     * 业务 Id
     */
    @TableField("biz_id")
    private Long bizId;

    /**
     * 业务项 Id
     */
    @TableField("biz_item_id")
    private Long bizItemId;

    /**
     * 业务单号
     */
    @TableField("biz_no")
    private String bizNo;
}
