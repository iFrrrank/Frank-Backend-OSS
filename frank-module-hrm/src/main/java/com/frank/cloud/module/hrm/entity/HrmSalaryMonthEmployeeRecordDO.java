package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_month_employee_record", autoResultMap = true)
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
     * 薪资项值随员工月度工资记录整体维护
     */
    @TableField(value = "option_values", typeHandler = JacksonTypeHandler.class)
    private List<OptionValue> optionValues;

    /**
     * 薪资项值
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OptionValue {

        /**
         * 薪资项编码
         * 关联 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;

        /**
         * 薪资项名称
         * 关联 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;

        /**
         * 薪资项金额
         */
        private BigDecimal value;
    }
}
