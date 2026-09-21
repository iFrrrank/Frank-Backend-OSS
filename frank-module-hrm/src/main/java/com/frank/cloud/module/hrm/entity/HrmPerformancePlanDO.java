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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_performance_plan")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformancePlanDO extends BaseDO {

    /**
     * 绩效计划 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 计划名称
     */
    @TableField("name")
    private String name;

    /**
     * 周期类型
     */
    @TableField("cycle_type")
    private Integer cycleType;

    /**
     * 周期
     */
    @TableField("cycle")
    private String cycle;

    /**
     * 季度
     */
    @TableField("quarter")
    private Integer quarter;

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
     * 说明
     */
    @TableField("description")
    private String description;

    /**
     * 考评范围 JSON
     */
    @TableField("scopes")
    private String scopes;

    /**
     * 指标模板 Id
     */
    @TableField("assessment_template_id")
    private Long assessmentTemplateId;

    /**
     * 指标快照 JSON
     */
    @TableField("assessment_config")
    private String assessmentConfig;

    /**
     * 结果模板 Id
     */
    @TableField("result_template_id")
    private Long resultTemplateId;

    /**
     * 结果快照 JSON
     */
    @TableField("result_config")
    private String resultConfig;

    /**
     * 指标制定方式
     */
    @TableField("quota_setting_type")
    private Integer quotaSettingType;

    /**
     * 是否目标确认
     */
    @TableField("target_confirmation")
    private Boolean targetConfirmation;

    /**
     * 目标确认节点 JSON
     */
    @TableField("target_confirmation_stage")
    private String targetConfirmationStage;

    /**
     * 评分节点 JSON
     */
    @TableField("review_stages")
    private String reviewStages;

    /**
     * 是否结果审核
     */
    @TableField("result_audit")
    private Boolean resultAudit;

    /**
     * 结果审核节点 JSON
     */
    @TableField("result_audit_stages")
    private String resultAuditStages;

    /**
     * 是否结果确认
     */
    @TableField("result_confirmation")
    private Boolean resultConfirmation;

    /**
     * 申诉节点 JSON
     */
    @TableField("appeal_stages")
    private String appealStages;

    /**
     * 申诉超时天数
     */
    @TableField("appeal_timeout_days")
    private Integer appealTimeoutDays;

    /**
     * 申诉超时动作
     */
    @TableField("appeal_timeout_action")
    private Integer appealTimeoutAction;

    /**
     * 是否同步薪资
     */
    @TableField("sync_to_salary")
    private Boolean syncToSalary;

    /**
     * 计薪月份
     */
    @TableField("paid_for_month")
    private String paidForMonth;

    /**
     * 当前阶段
     */
    @TableField("stage_type")
    private Integer stageType;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 下一操作
     */
    @TableField("operation_type")
    private Integer operationType;

    /**
     * 终止时间
     */
    @TableField("terminate_time")
    private LocalDateTime terminateTime;
}
