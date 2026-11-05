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
@TableName(value = "promotion_seckill_activity", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PromotionSeckillActivityDO extends BaseDO {

    /**
     * 秒杀活动 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 秒杀活动商品
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 秒杀活动名称
     */
    @TableField("name")
    private String name;

    /**
     * 活动状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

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
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 秒杀时段 Id 数组
     */
    @TableField(value = "config_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> configIds;

    /**
     * 总限购数量
     */
    @TableField("total_limit_count")
    private Integer totalLimitCount;

    /**
     * 单次限够数量
     */
    @TableField("single_limit_count")
    private Integer singleLimitCount;

    /**
     * 秒杀库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 秒杀总库存
     */
    @TableField("total_stock")
    private Integer totalStock;
}
