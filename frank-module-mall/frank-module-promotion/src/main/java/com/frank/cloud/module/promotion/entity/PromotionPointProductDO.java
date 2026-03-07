package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_point_product")
@EqualsAndHashCode(callSuper = true)
public class PromotionPointProductDO extends BaseDO {

    /**
     * 积分商城商品 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 积分商城活动 Id
     * 关联 {@link PromotionPointActivityDO#getId()}
     */
    @TableField("activity_id")
    private Long activityId;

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
     * 可兑换次数
     */
    @TableField("count")
    private Integer count;

    /**
     * 所需兑换积分
     */
    @TableField("point")
    private Integer point;

    /**
     * 所需兑换金额，单位：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 积分商城商品库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 积分商城商品状态
     * 参见 {@link CommonStatusEnum} 枚举类
     */
    @TableField("activity_status")
    private Integer activityStatus;
}
