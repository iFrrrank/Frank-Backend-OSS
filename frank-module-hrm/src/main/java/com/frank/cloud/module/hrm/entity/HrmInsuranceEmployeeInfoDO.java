package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Builder
@ToString(callSuper = true)
@Accessors(chain = true)
@TableName("hrm_insurance_employee_info")
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class HrmInsuranceEmployeeInfoDO extends BaseDO {

    /**
     * 员工参保资料 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 当前参保方案 Id
     */
    @TableField("scheme_id")
    private Long schemeId;

    /**
     * 是否首次参保
     */
    @TableField("first_social_security")
    private Boolean firstSocialSecurity;

    /**
     * 是否首次缴纳公积金
     */
    @TableField("first_accumulation_fund")
    private Boolean firstAccumulationFund;

    /**
     * 社保账号
     */
    @TableField("social_security_number")
    private String socialSecurityNumber;

    /**
     * 公积金账号
     */
    @TableField("accumulation_fund_number")
    private String accumulationFundNumber;

    /**
     * 社保起缴月份
     */
    @TableField("social_security_start_month")
    private LocalDateTime socialSecurityStartMonth;
}
