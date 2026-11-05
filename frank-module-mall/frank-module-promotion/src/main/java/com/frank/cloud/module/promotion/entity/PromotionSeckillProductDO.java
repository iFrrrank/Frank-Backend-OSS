package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "promotion_seckill_product", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PromotionSeckillProductDO extends BaseDO {

    /**
     * 秒杀参与商品 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 秒杀活动 id
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 秒杀时段 Id 数组
     */
    @TableField(value = "config_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> configIds;

    /**
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品 SKU Id
     */
    @TableField("sku_id")
    private Long skuId;

    /**
     * 秒杀金额，单位：分
     */
    @TableField("seckill_price")
    private Integer seckillPrice;

    /**
     * 秒杀库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 秒杀商品状态
     */
    @TableField("activity_status")
    private Integer activityStatus;

    /**
     * 活动开始时间点
     */
    @TableField("activity_start_time")
    private LocalDateTime activityStartTime;

    /**
     * 活动结束时间点
     */
    @TableField("activity_end_time")
    private LocalDateTime activityEndTime;
}
