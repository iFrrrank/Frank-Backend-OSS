package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_performance_assessment_template")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentTemplateDO extends BaseDO {

    /**
     * 绩效考核指标模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 模板说明
     */
    @TableField("illustrate")
    private String illustrate;

    /**
     * 计分方式
     */
    @TableField("score_calculation")
    private Integer scoreCalculation;

    /**
     * 分数上限类型
     */
    @TableField("upper_limit_type")
    private Integer upperLimitType;

    /**
     * 分数上限
     */
    @TableField("upper_limit_score")
    private BigDecimal upperLimitScore;

    /**
     * 维度数量
     */
    @TableField("dimension_count")
    private Integer dimensionCount;

    /**
     * 指标数量
     */
    @TableField("quota_count")
    private Integer quotaCount;

    /**
     * 维度和指标 JSON
     */
    @TableField("dimensions")
    private String dimensions;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;
}
