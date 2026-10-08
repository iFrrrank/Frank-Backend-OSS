package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * HRM 工资条发放记录 DO
 * 同一月度工资表可以分多批次发放工资条，因此发放记录保持独立实体。
 */
@Data
@Builder
@ToString
@Accessors(chain = true)
@TableName("hrm_salary_slip_send_record")
@EqualsAndHashCode(callSuper = true)
public class HrmSalarySlipSendRecordDO extends BaseDO {

    /**
     * 工资条发放记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 月度工资表编号
     * 关联 {@link HrmSalaryMonthRecordDO#getId()}
     */
    @TableField("month_record_id")
    private Long monthRecordId;

    /**
     * 工资表总人数
     */
    @TableField("employee_count")
    private Integer employeeCount;

    /**
     * 本批次发放人数
     */
    @TableField("send_employee_count")
    private Integer sendEmployeeCount;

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
}
