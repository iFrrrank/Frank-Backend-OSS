package com.frank.cloud.module.trade.entity;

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
@TableName("trade_delivery_express")
@EqualsAndHashCode(callSuper = true)
public class DeliveryExpressDO extends BaseDO {

    /**
     * 快递公司 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 快递公司编码
     */
    @TableField("code")
    private String code;

    /**
     * 快递公司名称
     */
    @TableField("name")
    private String name;

    /**
     * 快递公司 logo
     */
    @TableField("logo")
    private String logo;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 状态
     */
    @TableField("status")
    private Byte status;
}
