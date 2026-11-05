package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "promotion_reward_activity", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PromotionRewardActivityDO extends BaseDO {

    /**
     * 活动 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 活动标题
     */
    @TableField("name")
    private String name;

    /**
     * 活动状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 条件类型
     */
    @TableField("condition_type")
    private Integer conditionType;

    /**
     * 商品范围
     */
    @TableField("product_scope")
    private Integer productScope;

    /**
     * 商品 SPU Ids
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> productScopeValues;

    /**
     * 商品 SPU  Id的数组
     */
    @TableField("product_spu_ids")
    private String productSpuIds;

    /**
     * 优惠规则的数组
     */
    @TableField(value = "rules", typeHandler = JacksonTypeHandler.class)
    private List<Rule> rules;

    /**
     * 优惠规则
     */
    @Data
    public static class Rule implements Serializable {

        /**
         * 优惠门槛
         * 1. 满 N 元，单位：分
         * 2. 满 N 件
         */
        private Integer limit;

        /**
         * 优惠价格，单位：分
         */
        private Integer discountPrice;

        /**
         * 是否包邮
         */
        private Boolean freeDelivery;

        /**
         * 赠送的积分
         */
        private Integer point;

        /**
         * 赠送的优惠劵
         * key: 优惠劵模版 Id
         * value：对应的优惠券数量
         * 目的：用于订单支付后赠送优惠券
         */
        private Map<Long, Integer> giveCouponTemplateCounts;
    }
}
