package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.IntegerListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_delivery_express_template_charge", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class DeliveryExpressTemplateChargeDO extends BaseDO {

    /**
     * 快递运费模板计费配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 快递运费模板 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 配送区域 Id
     */
    @TableField(value = "area_ids", typeHandler = IntegerListTypeHandler.class)
    private List<Integer> areaIds;

    /**
     * 配送计费方式
     */
    @TableField("charge_mode")
    private Integer chargeMode;

    /**
     * 首件数量
     */
    @TableField("start_count")
    private Double startCount;

    /**
     * 起步价，单位：分
     */
    @TableField("start_price")
    private Integer startPrice;

    /**
     * 续件数量
     */
    @TableField("extra_count")
    private Double extraCount;

    /**
     * 额外价，单位：分
     */
    @TableField("extra_price")
    private Integer extraPrice;
}
