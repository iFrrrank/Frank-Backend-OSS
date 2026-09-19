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

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_salary_config")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryConfigDO extends BaseDO {

    /**
     * 薪资配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 计薪周期开始日
     */
    @TableField("cycle_start_day")
    private Integer cycleStartDay;

    /**
     * 计薪周期结束日
     */
    @TableField("cycle_end_day")
    private Integer cycleEndDay;

    /**
     * 起始年份
     */
    @TableField("start_year")
    private Integer startYear;

    /**
     * 起始月份
     */
    @TableField("start_month")
    private Integer startMonth;

    /**
     * 社保对应月份
     */
    @TableField("social_security_month_type")
    private Integer socialSecurityMonthType;
}
