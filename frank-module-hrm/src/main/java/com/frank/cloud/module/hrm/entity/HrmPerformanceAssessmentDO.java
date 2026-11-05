package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.StringListTypeHandler;
import com.frank.cloud.module.enums.HrmPerformanceAppealStatusEnum;
import com.frank.cloud.module.enums.HrmPerformanceAssessmentProcessStatusEnum;
import com.frank.cloud.module.enums.HrmPerformanceConfirmationResultEnum;
import com.frank.cloud.module.enums.HrmPerformancePlanStatusEnum;
import com.frank.cloud.module.enums.HrmPerformanceResultAuditStatusEnum;
import com.frank.cloud.module.enums.HrmPerformanceStageTypeEnum;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "hrm_performance_assessment", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentDO extends BaseDO {

    /**
     * 员工绩效考核 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 绩效计划 Id
     * 关联 {@link HrmPerformancePlanDO#getId()}
     */
    @TableField("plan_id")
    private Long planId;

    /**
     * 员工 Id
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 考核状态
     * 枚举 {@link HrmPerformancePlanStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 流程处理状态
     * 枚举 {@link HrmPerformanceAssessmentProcessStatusEnum}
     */
    @TableField("process_status")
    private Integer processStatus;

    /**
     * 当前业务阶段类型
     * 枚举 {@link HrmPerformanceStageTypeEnum}
     */
    @TableField("stage_type")
    private Integer stageType;

    /**
     * 当前阶段排序
     */
    @TableField("stage_sort")
    private Integer stageSort;

    /**
     * 综合得分
     */
    @TableField("score")
    private BigDecimal score;

    /**
     * 结果等级
     */
    @TableField("result_level")
    private String resultLevel;

    /**
     * 绩效系数
     */
    @TableField("coefficient")
    private BigDecimal coefficient;

    /**
     * 目标确认结果
     * 枚举 {@link HrmPerformanceConfirmationResultEnum}
     */
    @TableField("target_confirmation_result")
    private Integer targetConfirmationResult;

    /**
     * 目标确认意见
     */
    @TableField("target_confirmation_comment")
    private String targetConfirmationComment;

    /**
     * 目标确认时间
     */
    @TableField("target_confirmation_time")
    private LocalDateTime targetConfirmationTime;

    /**
     * 自评说明
     */
    @TableField("self_comment")
    private String selfComment;

    /**
     * 他评说明
     */
    @TableField("reviewer_comment")
    private String reviewerComment;

    /**
     * 结果说明
     */
    @TableField("result_comment")
    private String resultComment;

    /**
     * 结果确认时间
     */
    @TableField("result_confirmation_time")
    private LocalDateTime resultConfirmationTime;

    /**
     * 结果审核状态
     * 枚举 {@link HrmPerformanceResultAuditStatusEnum}
     */
    @TableField("result_audit_status")
    private Integer resultAuditStatus;

    /**
     * 结果审核时间
     */
    @TableField("result_audit_time")
    private LocalDateTime resultAuditTime;

    /**
     * 结果审核意见
     */
    @TableField("result_audit_reason")
    private String resultAuditReason;

    /**
     * 申诉原因
     */
    @TableField("appeal_reason")
    private String appealReason;

    /**
     * 申诉附件地址列表
     */
    @TableField(value = "appeal_file_urls", typeHandler = StringListTypeHandler.class)
    private List<String> appealFileUrls;

    /**
     * 申诉提交时间
     */
    @TableField("appeal_submit_time")
    private LocalDateTime appealSubmitTime;

    /**
     * 申诉状态
     * 枚举 {@link HrmPerformanceAppealStatusEnum}
     */
    @TableField("appeal_status")
    private Integer appealStatus;

    /**
     * 申诉完成时间
     */
    @TableField("appeal_time")
    private LocalDateTime appealTime;

    /**
     * 申诉处理意见
     */
    @TableField("appeal_comment")
    private String appealComment;

    /**
     * 归档时间
     */
    @TableField("archive_time")
    private LocalDateTime archiveTime;
}
