package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.HrmSalarySlipReadStatusEnum;
import com.frank.cloud.module.enums.HrmSalarySlipTemplateOptionTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * HRM 工资条 DO
 */
@Data
@Builder
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_slip", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class HrmSalarySlipDO extends BaseDO {

    /**
     * 工资条 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 工资条发放记录编号
     * 关联 {@link HrmSalarySlipSendRecordDO#getId()}
     */
    @TableField("send_record_id")
    private Long sendRecordId;

    /**
     * 员工月度工资记录编号
     * 关联 {@link HrmSalaryMonthEmployeeRecordDO#getId()}
     */
    @TableField("month_employee_record_id")
    private Long monthEmployeeRecordId;

    /**
     * 员工 Id
     * 关联 {@link HrmEmployeeDO#getId()}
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
     * 阅读状态
     * 枚举 {@link HrmSalarySlipReadStatusEnum}
     */
    @TableField("read_status")
    private Integer readStatus;

    /**
     * 实发工资
     */
    @TableField("real_pay_salary")
    private BigDecimal realPaySalary;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 工资条项（工资条内容快照 JSON）
     * 工资条项随员工工资条整体维护，通过 {@link Option#getChildren()} 表达父子关系
     */
    @TableField(value = "options", typeHandler = JacksonTypeHandler.class)
    private List<Option> options;

    /**
     * 工资条项快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Option {

        /**
         * 名称
         * 关联 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;

        /**
         * 类型
         * 枚举 {@link HrmSalarySlipTemplateOptionTypeEnum}
         */
        private Integer type;

        /**
         * 薪资项编码
         * 关联 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;

        /**
         * 金额
         */
        private BigDecimal value;

        /**
         * 说明
         */
        private String remark;

        /**
         * 排序
         * 来源 {@link HrmSalarySlipTemplateDO.Option#getSort()}
         */
        private Integer sort;

        /**
         * 子项
         */
        private List<Option> children;
    }
}
