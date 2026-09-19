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
@TableName("hrm_salary_change_record")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryChangeRecordDO extends BaseDO {

    /**
     * 定薪调薪记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 记录类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 调整原因
     */
    @TableField("reason")
    private Integer reason;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 生效时间
     */
    @TableField("effect_time")
    private LocalDateTime effectTime;

    /**
     * 调整前正式薪资
     */
    @TableField("before_total")
    private BigDecimal beforeTotal;

    /**
     * 调整后正式薪资
     */
    @TableField("after_total")
    private BigDecimal afterTotal;

    /**
     * 调整前试用期薪资
     */
    @TableField("probation_before_total")
    private BigDecimal probationBeforeTotal;

    /**
     * 调整后试用期薪资
     */
    @TableField("probation_after_total")
    private BigDecimal probationAfterTotal;

    /**
     * 正式工资项后态快照 JSON
     */
    @TableField("salary_options")
    private String salaryOptions;

    /**
     * 试用期工资项后态快照 JSON
     */
    @TableField("probation_salary_options")
    private String probationSalaryOptions;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
