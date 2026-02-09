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

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_bargain_help")
@EqualsAndHashCode(callSuper = true)
public class PromotionBargainHelpDO extends BaseDO {

    /**
     * 砍价助力 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 砍价活动名称
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 砍价记录 Id
     */
    @TableField("record_id")
    private Long recordId;

    /**
     * 减少砍价，单位：分
     */
    @TableField("reduce_price")
    private Integer reducePrice;
}
