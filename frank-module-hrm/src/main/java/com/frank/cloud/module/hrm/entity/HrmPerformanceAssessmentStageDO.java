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
import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_performance_assessment_stage")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentStageDO extends BaseDO {

    /**
     * 绩效考核阶段 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工考核 Id
     */
    @TableField("assessment_id")
    private Long assessmentId;

    /**
     * 阶段类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 阶段名称
     */
    @TableField("name")
    private String name;

    /**
     * 处理员工 Id
     */
    @TableField("handler_employee_id")
    private Long handlerEmployeeId;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 评分人类型
     */
    @TableField("rater_type")
    private Integer raterType;

    /**
     * 评分权重
     */
    @TableField("weight")
    private BigDecimal weight;

    /**
     * 评分方式
     */
    @TableField("scoring_type")
    private Integer scoringType;

    /**
     * 可见内容
     */
    @TableField("visible_content")
    private Integer visibleContent;

    /**
     * 是否必填评语
     */
    @TableField("required_setting")
    private Boolean requiredSetting;

    /**
     * 是否允许驳回
     */
    @TableField("reject_authority")
    private Boolean rejectAuthority;

    /**
     * 阶段得分
     */
    @TableField("score")
    private BigDecimal score;

    /**
     * 阶段等级
     */
    @TableField("result_level")
    private String resultLevel;

    /**
     * 评语
     */
    @TableField("comment")
    private String comment;

    /**
     * 驳回原因
     */
    @TableField("reject_reason")
    private String rejectReason;

    /**
     * 提交时间
     */
    @TableField("submit_time")
    private LocalDateTime submitTime;

    /**
     * 截止时间
     */
    @TableField("deadline_time")
    private LocalDateTime deadlineTime;
}
