package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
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

/**
 * FMS 利润表配置 DO
 */
@TableName("fms_income_statement_config")
@KeySequence("fms_income_statement_config_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsIncomeStatementConfigDO extends BaseDO {

    /**
     * 利润表配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 配置名称
     */
    @TableField("name")
    private String name;
    /**
     * 行次
     */
    @TableField("row_no")
    private Integer rowNo;
    /**
     * 公式
     */
    @TableField("formula")
    private String formula;
    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
    /**
     * 是否可编辑
     */
    @TableField("editable")
    private Boolean editable;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 层级
     */
    @TableField("level")
    private Integer level;
}
