package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_bargain_activity")
@EqualsAndHashCode(callSuper = true)
public class PromotionBargainActivityDO extends BaseDO {

    /**
     * 砍价活动 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 砍价活动名称
     */
    @TableField("name")
    private String name;

    /**
     * 活动开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 活动结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 活动状态
     */
    @TableField("status")
    private Integer status;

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
     * 砍价起始价格，单位分
     */
    @TableField("bargain_first_price")
    private Integer bargainFirstPrice;

    /**
     * 砍价底价，单位：分
     */
    @TableField("bargain_min_price")
    private Integer bargainMinPrice;

    /**
     * 砍价库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 砍价总库存
     */
    @TableField("total_stock")
    private Integer totalStock;

    /**
     * 砍价人数
     */
    @TableField("help_max_count")
    private Integer helpMaxCount;

    /**
     * 最大帮砍次数
     */
    @TableField("bargain_count")
    private Integer bargainCount;

    /**
     * 总限购数量
     */
    @TableField("total_limit_count")
    private Integer totalLimitCount;

    /**
     * 用户每次砍价的最小金额，单位：分
     */
    @TableField("random_min_price")
    private Integer randomMinPrice;

    /**
     * 用户每次砍价的最大金额，单位：分
     */
    @TableField("random_max_price")
    private Integer randomMaxPrice;
}
