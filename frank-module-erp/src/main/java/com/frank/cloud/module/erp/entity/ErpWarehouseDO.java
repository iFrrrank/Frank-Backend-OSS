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
@TableName("erp_warehouse")
@EqualsAndHashCode(callSuper = true)
public class ErpWarehouseDO extends BaseDO {

    /**
     * 仓库 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 仓库名称
     */
    @TableField("name")
    private String name;

    /**
     * 仓库地址
     */
    @TableField("address")
    private String address;

    /**
     * 排序
     */
    @TableField("sort")
    private Long sort;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 负责人
     */
    @TableField("principal")
    private String principal;

    /**
     * 仓储费，单位：元
     */
    @TableField("warehouse_price")
    private BigDecimal warehousePrice;

    /**
     * 搬运费，单位：元
     */
    @TableField("truckage_price")
    private BigDecimal truckagePrice;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否默认
     */
    @TableField("default_status")
    private Boolean defaultStatus;
}
