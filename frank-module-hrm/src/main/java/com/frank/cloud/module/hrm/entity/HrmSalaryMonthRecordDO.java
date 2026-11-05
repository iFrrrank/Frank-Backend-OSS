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
import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_month_record", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryMonthRecordDO extends BaseDO {

    /**
     * 月度工资表 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 工资表标题
     */
    @TableField("title")
    private String title;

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
     * 计薪开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 计薪结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 员工人数
     */
    @TableField("employee_count")
    private Integer employeeCount;

    /**
     * 应发工资
     */
    @TableField("expected_pay_salary")
    private BigDecimal expectedPaySalary;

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
     * 个人社保
     */
    @TableField("personal_insurance_amount")
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金
     */
    @TableField("personal_provident_fund_amount")
    private BigDecimal personalProvidentFundAmount;

    /**
     * 企业社保
     */
    @TableField("corporate_insurance_amount")
    private BigDecimal corporateInsuranceAmount;

    /**
     * 企业公积金
     */
    @TableField("corporate_provident_fund_amount")
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 工资项表头快照 JSON
     */
    @TableField(value = "option_headers", typeHandler = JacksonTypeHandler.class)
    private List<OptionHeader> optionHeaders;

    /**
     * 薪资项表头快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OptionHeader {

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
         * 子薪资项
         */
        private List<OptionHeader> children;
    }
}
