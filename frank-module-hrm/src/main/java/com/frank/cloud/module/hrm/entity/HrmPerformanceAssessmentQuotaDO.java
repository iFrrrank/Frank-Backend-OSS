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
@TableName("hrm_performance_assessment_quota")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentQuotaDO extends BaseDO {

    /**
     * 员工绩效考核指标 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工绩效考核 Id
     */
    @TableField("assessment_id")
    private Long assessmentId;

    /**
     * 考核维度 Id
     */
    @TableField("dimension_id")
    private Long dimensionId;

    /**
     * 是否预置指标
     */
    @TableField("preset")
    private Boolean preset;

    /**
     * 指标名称
     */
    @TableField("name")
    private String name;

    /**
     * 指标说明
     */
    @TableField("description")
    private String description;

    /**
     * 评分标准
     */
    @TableField("standard")
    private String standard;

    /**
     * 指标权重
     */
    @TableField("weight")
    private BigDecimal weight;

    /**
     * 评分类型
     */
    @TableField("score_type")
    private Integer scoreType;

    /**
     * 目标值
     */
    @TableField("target_value")
    private String targetValue;

    /**
     * 实际值
     */
    @TableField("actual_value")
    private String actualValue;

    /**
     * 自评汇总分
     */
    @TableField("self_score")
    private BigDecimal selfScore;

    /**
     * 他评汇总分
     */
    @TableField("reviewer_score")
    private BigDecimal reviewerScore;

    /**
     * 最终指标得分
     */
    @TableField("final_score")
    private BigDecimal finalScore;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;
}
