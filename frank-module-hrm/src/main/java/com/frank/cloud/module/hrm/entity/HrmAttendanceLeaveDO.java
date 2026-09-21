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
@TableName("hrm_attendance_leave")
@EqualsAndHashCode(callSuper = true)
public class HrmAttendanceLeaveDO extends BaseDO {

    /**
     * 请假记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 请假类型
     */
    @TableField("type")
    private String type;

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
     * 请假天数
     */
    @TableField("day")
    private BigDecimal day;

    /**
     * 请假理由
     */
    @TableField("reason")
    private String reason;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * BPM 流程状态
     */
    @TableField("approval_status")
    private Integer approvalStatus;

    /**
     * BPM 流程实例 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 审批结束时间
     */
    @TableField("approval_time")
    private LocalDateTime approvalTime;

    /**
     * 审批或取消原因
     */
    @TableField("approval_reason")
    private String approvalReason;
}
