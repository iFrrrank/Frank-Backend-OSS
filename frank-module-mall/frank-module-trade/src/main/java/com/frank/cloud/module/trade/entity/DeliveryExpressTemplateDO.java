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
@TableName("trade_delivery_express_template")
@EqualsAndHashCode(callSuper = true)
public class DeliveryExpressTemplateDO extends BaseDO {

    /**
     * 快递运费模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 配送计费方式
     */
    @TableField("charge_mode")
    private Byte chargeMode;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;
}
