package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmEmployeeStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeTypeEnum;
import com.frank.cloud.module.enums.HrmPerformancePlanScopeTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceRaterTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceReviewScoringTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceReviewVisibleContentEnum;
import com.frank.cloud.module.hrm.entity.HrmPerformanceResultTemplateDO.Level;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_performance_plan", autoResultMap = true)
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
    @TableField(value = "scopes", typeHandler = JacksonTypeHandler.class)
    private List<Scope> scopes;

    /**
     * 指标模板 Id
     */
    @TableField("assessment_template_id")
    private Long assessmentTemplateId;

    /**
     * 指标快照 JSON
     */
    @TableField(value = "assessment_config", typeHandler = JacksonTypeHandler.class)
    private HrmPerformanceAssessmentTemplateDO.AssessmentConfig assessmentConfig;

    /**
     * 结果模板 Id
     */
    @TableField("result_template_id")
    private Long resultTemplateId;

    /**
     * 结果快照 JSON
     */
    @TableField(value = "result_config", typeHandler = JacksonTypeHandler.class)
    private ResultConfig resultConfig;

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
    @TableField(value = "target_confirmation_stage", typeHandler = JacksonTypeHandler.class)
    private HandlerStage targetConfirmationStage;

    /**
     * 评分节点 JSON
     */
    @TableField(value = "review_stages", typeHandler = JacksonTypeHandler.class)
    private List<ReviewStage> reviewStages;

    /**
     * 是否结果审核
     */
    @TableField("result_audit")
    private Boolean resultAudit;

    /**
     * 结果审核节点 JSON
     */
    @TableField(value = "result_audit_stages", typeHandler = JacksonTypeHandler.class)
    private List<HandlerStage> resultAuditStages;

    /**
     * 是否结果确认
     */
    @TableField("result_confirmation")
    private Boolean resultConfirmation;

    /**
     * 申诉节点 JSON
     */
    @TableField(value = "appeal_stages", typeHandler = JacksonTypeHandler.class)
    private List<HandlerStage> appealStages;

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


    /**
     * 绩效计划考评范围
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Scope {

        /**
         * 范围类型
         * <p>
         * 枚举 {@link HrmPerformancePlanScopeTypeEnum}
         */
        private Integer type;

        /**
         * 员工编号列表
         * <p>
         * 关联 {@link HrmEmployeeDO#getId()}
         */
        private List<Long> employeeIds;
        /**
         * 部门编号列表
         * <p>
         * 关联 {@link DeptRespDTO#getId()}
         */
        private List<Long> deptIds;
        /**
         * 聘用形式
         * <p>
         * 枚举 {@link HrmEmployeeTypeEnum}
         */
        private Integer employeeType;
        /**
         * 员工状态列表
         * <p>
         * 枚举 {@link HrmEmployeeStatusEnum}
         */
        private List<Integer> employeeStatuses;
    }

    /**
     * 绩效计划评分阶段
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReviewStage {

        /**
         * 评分阶段名称
         */
        private String name;
        /**
         * 评分人
         */
        private HandlerStage rater;
        /**
         * 评分权重
         */
        private BigDecimal weight;
        /**
         * 评分方式
         * <p>
         * 枚举 {@link HrmPerformanceReviewScoringTypeEnum}
         */
        private Integer scoringType;
        /**
         * 评分内容可见范围
         * <p>
         * 枚举 {@link HrmPerformanceReviewVisibleContentEnum}
         */
        private Integer visibleContent;
        /**
         * 评语是否必填
         */
        private Boolean requiredSetting;
        /**
         * 是否允许驳回
         */
        private Boolean rejectAuthority;
    }

    /**
     * 绩效计划处理节点
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HandlerStage {

        /**
         * 处理人类型
         * <p>
         * 枚举 {@link HrmPerformanceRaterTypeEnum}
         */
        private Integer type;
        /**
         * 上级或部门层级
         */
        private Integer level;
        /**
         * 指定处理员工编号
         * <p>
         * 关联 {@link HrmEmployeeDO#getId()}
         */
        private Long employeeId;
    }

    /**
     * 绩效结果配置快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResultConfig {

        /**
         * 模板名称
         */
        private String name;
        /**
         * 结果等级配置
         */
        private List<Level> levels;
    }
}
