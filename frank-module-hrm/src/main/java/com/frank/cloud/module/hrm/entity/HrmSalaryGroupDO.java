package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "hrm_salary_group", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryGroupDO extends BaseDO {

    /**
     * 默认月计薪天数
     */
    public static final BigDecimal DEFAULT_SALARY_STANDARD = BigDecimal.valueOf(21.75);

    /**
     * 默认薪资变更计算规则
     */
    public static final String DEFAULT_CHANGE_RULE = "按转正/调薪前后的工资混合计算";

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
     * 关联 {@link DeptRespDTO#getId()}
     */
    @TableField(value = "dept_ids", typeHandler = JacksonTypeHandler.class)
    private List<Long> deptIds;

    /**
     * 适用员工 Id JSON
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    @TableField(value = "employee_ids", typeHandler = JacksonTypeHandler.class)
    private List<Long> employeeIds;

    /**
     * 计税规则 Id
     */
    @TableField("tax_rule_id")
    private Long taxRuleId;
}
