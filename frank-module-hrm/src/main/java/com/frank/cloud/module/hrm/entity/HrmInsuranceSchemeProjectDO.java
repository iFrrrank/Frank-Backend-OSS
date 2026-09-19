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
@TableName("hrm_insurance_scheme_project")
@EqualsAndHashCode(callSuper = true)
public class HrmInsuranceSchemeProjectDO extends BaseDO {

    /**
     * 项目 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 方案 Id
     */
    @TableField("scheme_id")
    private Long schemeId;

    /**
     * 项目类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 项目名称
     */
    @TableField("name")
    private String name;

    /**
     * 缴纳基数
     */
    @TableField("base_amount")
    private BigDecimal baseAmount;

    /**
     * 公司比例
     */
    @TableField("corporate_rate")
    private BigDecimal corporateRate;

    /**
     * 个人比例
     */
    @TableField("personal_rate")
    private BigDecimal personalRate;

    /**
     * 公司金额
     */
    @TableField("corporate_amount")
    private BigDecimal corporateAmount;

    /**
     * 个人金额
     */
    @TableField("personal_amount")
    private BigDecimal personalAmount;
}
