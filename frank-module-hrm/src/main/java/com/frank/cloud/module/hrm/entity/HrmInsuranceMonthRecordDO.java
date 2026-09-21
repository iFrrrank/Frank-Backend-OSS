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
@TableName("hrm_insurance_month_record")
@EqualsAndHashCode(callSuper = true)
public class HrmInsuranceMonthRecordDO extends BaseDO {

    /**
     * 月表 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 标题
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
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 参保人数
     */
    @TableField("insured_employee_count")
    private Integer insuredEmployeeCount;

    /**
     * 停保人数
     */
    @TableField("stopped_employee_count")
    private Integer stoppedEmployeeCount;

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
     * 公司社保
     */
    @TableField("corporate_insurance_amount")
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司公积金
     */
    @TableField("corporate_provident_fund_amount")
    private BigDecimal corporateProvidentFundAmount;
}
