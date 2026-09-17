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
import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("erp_stock_out")
@EqualsAndHashCode(callSuper = true)
public class ErpStockOutDO extends BaseDO {

    /**
     * 出库 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 出库单号
     */
    @TableField("no")
    private String no;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 出库时间
     */
    @TableField("out_time")
    private LocalDateTime outTime;

    /**
     * 合计数量
     */
    @TableField("total_count")
    private BigDecimal totalCount;

    /**
     * 合计金额，单位：元
     */
    @TableField("total_price")
    private BigDecimal totalPrice;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 附件 URL
     */
    @TableField("file_url")
    private String fileUrl;
}
