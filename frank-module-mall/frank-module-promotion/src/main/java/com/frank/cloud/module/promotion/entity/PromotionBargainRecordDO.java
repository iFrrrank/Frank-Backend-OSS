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
@TableName("promotion_bargain_record")
@EqualsAndHashCode(callSuper = true)
public class PromotionBargainRecordDO extends BaseDO {

    /**
     * 砍价记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 砍价活动名称
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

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
     * 砍价起始价格，单位：分
     */
    @TableField("bargain_first_price")
    private Integer bargainFirstPrice;

    /**
     * 当前砍价，单位：分
     */
    @TableField("bargain_price")
    private Integer bargainPrice;

    /**
     * 砍价状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 订单 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;
}
