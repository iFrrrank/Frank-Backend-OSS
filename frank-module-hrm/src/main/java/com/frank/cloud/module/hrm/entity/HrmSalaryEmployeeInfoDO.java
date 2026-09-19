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
@TableName("hrm_salary_employee_info")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryEmployeeInfoDO extends BaseDO {

    /**
     * 员工薪资档案 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 变更类型
     */
    @TableField("change_type")
    private Integer changeType;

    /**
     * 变更原因
     */
    @TableField("change_reason")
    private Integer changeReason;

    /**
     * 生效时间
     */
    @TableField("effect_time")
    private LocalDateTime effectTime;

    /**
     * 正式工资
     */
    @TableField("regular_salary")
    private BigDecimal regularSalary;

    /**
     * 试用期工资
     */
    @TableField("probation_salary")
    private BigDecimal probationSalary;

    /**
     * 正式工资项快照 JSON
     */
    @TableField("salary_options")
    private String salaryOptions;

    /**
     * 试用期工资项快照 JSON
     */
    @TableField("probation_salary_options")
    private String probationSalaryOptions;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
