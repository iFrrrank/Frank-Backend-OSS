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
@TableName("hrm_salary_group")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryGroupDO extends BaseDO {

    /**
     * 薪资组 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 薪资组名称
     */
    @TableField("name")
    private String name;

    /**
     * 月计薪标准天数
     */
    @TableField("salary_standard")
    private BigDecimal salaryStandard;

    /**
     * 转正、调薪月计算规则
     */
    @TableField("change_rule")
    private String changeRule;

    /**
     * 适用部门 Id JSON
     */
    @TableField("dept_ids")
    private String deptIds;

    /**
     * 适用员工 Id JSON
     */
    @TableField("employee_ids")
    private String employeeIds;

    /**
     * 计税规则 Id
     */
    @TableField("tax_rule_id")
    private Long taxRuleId;
}
