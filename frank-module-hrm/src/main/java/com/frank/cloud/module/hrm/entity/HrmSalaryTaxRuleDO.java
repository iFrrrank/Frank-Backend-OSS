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
@TableName("hrm_salary_tax_rule")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryTaxRuleDO extends BaseDO {

    /**
     * 计税规则 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 计税规则名称
     */
    @TableField("name")
    private String name;

    /**
     * 计税类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 是否计税
     */
    @TableField("tax_enabled")
    private Boolean taxEnabled;

    /**
     * 起征阈值
     */
    @TableField("threshold")
    private BigDecimal threshold;

    /**
     * 保留小数位数
     */
    @TableField("decimal_scale")
    private Integer decimalScale;

    /**
     * 计税周期类型
     */
    @TableField("cycle_type")
    private Integer cycleType;
}
