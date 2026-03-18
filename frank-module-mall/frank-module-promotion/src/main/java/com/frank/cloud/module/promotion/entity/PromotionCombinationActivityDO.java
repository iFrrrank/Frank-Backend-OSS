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
@TableName("promotion_combination_activity")
@EqualsAndHashCode(callSuper = true)
public class PromotionCombinationActivityDO extends BaseDO {

    /**
     * 活动 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 拼团名称
     */
    @TableField("name")
    private String name;

    /**
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 总限购数量
     */
    @TableField("total_limit_count")
    private Integer totalLimitCount;

    /**
     * 单次限购数量
     */
    @TableField("single_limit_count")
    private Integer singleLimitCount;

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
     * 购买人数
     */
    @TableField("user_size")
    private Integer userSize;

    /**
     * 虚拟成团
     */
    @TableField("virtual_group")
    private Boolean virtualGroup;

    /**
     * 活动状态，0：开启；1：关闭
     */
    @TableField("status")
    private Integer status;

    /**
     * 限制时长(小时)
     */
    @TableField("limit_duration")
    private Integer limitDuration;
}
