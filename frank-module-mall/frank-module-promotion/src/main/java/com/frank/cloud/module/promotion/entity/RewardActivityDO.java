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
@TableName("promotion_reward_activity")
@EqualsAndHashCode(callSuper = true)
public class RewardActivityDO extends BaseDO {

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
    private Byte status;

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
    private Byte conditionType;

    /**
     * 商品范围
     */
    @TableField("product_scope")
    private Byte productScope;

    /**
     * 商品 SPU  Id的数组
     */
    @TableField("product_spu_ids")
    private String productSpuIds;

    /**
     * 优惠规则的数组
     */
    @TableField("rules")
    private String rules;
}
