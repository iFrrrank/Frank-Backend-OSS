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
@TableName(value = "trade_delivery_express_template_free", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class DeliveryExpressTemplateFreeDO extends BaseDO {

    /**
     * 快递运费模板包邮配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 快递运费模板 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 包邮区域 Id
     */
    @TableField(value = "area_ids", typeHandler = IntegerListTypeHandler.class)
    private List<Integer> areaIds;

    /**
     * 包邮金额，单位：分
     */
    @TableField("free_price")
    private Integer freePrice;

    /**
     * 包邮件数
     */
    @TableField("free_count")
    private Integer freeCount;
}
