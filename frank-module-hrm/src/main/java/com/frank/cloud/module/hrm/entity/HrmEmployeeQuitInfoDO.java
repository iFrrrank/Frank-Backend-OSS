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
@TableName("hrm_employee_quit_info")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeQuitInfoDO extends BaseDO {

    /**
     * 离职信息 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 计划离职时间
     */
    @TableField("plan_quit_time")
    private LocalDateTime planQuitTime;

    /**
     * 申请离职时间
     */
    @TableField("apply_quit_time")
    private LocalDateTime applyQuitTime;

    /**
     * 薪资结算时间
     */
    @TableField("salary_settlement_time")
    private LocalDateTime salarySettlementTime;

    /**
     * 离职类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 离职原因
     */
    @TableField("reason")
    private Integer reason;

    /**
     * 离职前员工状态
     */
    @TableField("old_employee_status")
    private Integer oldEmployeeStatus;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
