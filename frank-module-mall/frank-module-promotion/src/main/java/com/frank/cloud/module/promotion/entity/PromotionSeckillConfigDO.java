package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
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
@TableName(value = "promotion_seckill_config", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PromotionSeckillConfigDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 秒杀时段名称
     */
    @TableField("name")
    private String name;

    /**
     * 开始时间点
     */
    @TableField("start_time")
    private String startTime;

    /**
     * 结束时间点
     */
    @TableField("end_time")
    private String endTime;

    /**
     * 秒杀主图
     */
    @TableField(value = "slider_pic_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> sliderPicUrls;

    /**
     * 活动状态
     */
    @TableField("status")
    private Integer status;
}
