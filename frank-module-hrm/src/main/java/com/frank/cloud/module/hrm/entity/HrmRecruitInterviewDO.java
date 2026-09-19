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
@TableName("hrm_recruit_interview")
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitInterviewDO extends BaseDO {

    /**
     * 面试 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 候选人 Id
     */
    @TableField("candidate_id")
    private Long candidateId;

    /**
     * 面试方式
     */
    @TableField("type")
    private Integer type;

    /**
     * 面试轮次
     */
    @TableField("stage_number")
    private Integer stageNumber;

    /**
     * 主面试官员工 Id
     */
    @TableField("interview_employee_id")
    private Long interviewEmployeeId;

    /**
     * 其他面试官员工 Id数组
     */
    @TableField("other_interview_employee_ids")
    private String otherInterviewEmployeeIds;

    /**
     * 面试时间
     */
    @TableField("interview_time")
    private LocalDateTime interviewTime;

    /**
     * 面试地址
     */
    @TableField("address")
    private String address;

    /**
     * 面试结果
     */
    @TableField("result")
    private Integer result;

    /**
     * 面试评价
     */
    @TableField("evaluate")
    private String evaluate;

    /**
     * 取消原因
     */
    @TableField("cancel_reason")
    private String cancelReason;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
