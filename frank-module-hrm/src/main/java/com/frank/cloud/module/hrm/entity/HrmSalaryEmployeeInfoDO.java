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
@Builder
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_employee_info", autoResultMap = true)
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
    @TableField(value = "salary_options", typeHandler = JacksonTypeHandler.class)
    private List<SalaryOption> salaryOptions;

    /**
     * 试用期工资项快照 JSON
     */
    @TableField(value = "probation_salary_options", typeHandler = JacksonTypeHandler.class)
    private List<SalaryOption> probationSalaryOptions;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 薪资项快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SalaryOption {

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
