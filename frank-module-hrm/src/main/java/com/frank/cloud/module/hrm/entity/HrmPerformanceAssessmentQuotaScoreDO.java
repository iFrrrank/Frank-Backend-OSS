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
@TableName("hrm_performance_assessment_quota_score")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentQuotaScoreDO extends BaseDO {

    /**
     * 员工绩效考核指标评分 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工绩效考核阶段 Id
     */
    @TableField("assessment_stage_id")
    private Long assessmentStageId;

    /**
     * 员工绩效考核指标 Id
     */
    @TableField("assessment_quota_id")
    private Long assessmentQuotaId;

    /**
     * 指标得分
     */
    @TableField("score")
    private BigDecimal score;

    /**
     * 指标评语
     */
    @TableField("comment")
    private String comment;
}
