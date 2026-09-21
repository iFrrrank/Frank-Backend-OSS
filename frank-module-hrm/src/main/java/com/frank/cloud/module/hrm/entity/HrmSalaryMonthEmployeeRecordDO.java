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
@TableName("hrm_salary_month_employee_record")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryMonthEmployeeRecordDO extends BaseDO {

    /**
     * 员工月度工资记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 月度工资表 Id
     */
    @TableField("month_record_id")
    private Long monthRecordId;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 年份
     */
    @TableField("year")
    private Integer year;

    /**
     * 月份
     */
    @TableField("month")
    private Integer month;

    /**
     * 实际工作天数
     */
    @TableField("actual_work_day")
    private BigDecimal actualWorkDay;

    /**
     * 应工作天数
     */
    @TableField("need_work_day")
    private BigDecimal needWorkDay;

    /**
     * 应发工资
     */
    @TableField("expected_pay_salary")
    private BigDecimal expectedPaySalary;

    /**
     * 应税工资
     */
    @TableField("taxable_salary")
    private BigDecimal taxableSalary;

    /**
     * 个人所得税
     */
    @TableField("personal_tax")
    private BigDecimal personalTax;

    /**
     * 实发工资
     */
    @TableField("real_pay_salary")
    private BigDecimal realPaySalary;

    /**
     * 员工工资项值快照 JSON
     */
    @TableField("option_values")
    private String optionValues;
}
