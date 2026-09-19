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

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_performance_assessment_appeal_record")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentAppealRecordDO extends BaseDO {

    /**
     * 员工绩效考核申诉 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工绩效考核 Id
     */
    @TableField("assessment_id")
    private Long assessmentId;

    /**
     * 员工绩效考核阶段 Id
     */
    @TableField("stage_id")
    private Long stageId;

    /**
     * 处理状态
     */
    @TableField("status")
    private Integer status;
}
