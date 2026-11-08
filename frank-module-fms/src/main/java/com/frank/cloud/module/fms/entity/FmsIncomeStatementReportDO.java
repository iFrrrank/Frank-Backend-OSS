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

import java.math.BigDecimal;

/**
 * FMS 利润表数据 DO
 * <p>
 * 按会计期间保存报表配置的快照：名称、行次、公式、显示顺序、是否可编辑和层级冗余自 {@link FmsIncomeStatementConfigDO}，保证历史期间报表保留当时的公式，不受后续公式调整影响
 */
@TableName("fms_income_statement_report")
@KeySequence("fms_income_statement_report_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsIncomeStatementReportDO extends BaseDO {

    /**
     * 利润表数据 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 报表期间类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsReportPeriodTypeEnum}
     */
    @TableField("type")
    private Integer type;
    /**
     * 开始会计期间，格式为 yyyyMM
     */
    @TableField("from_period")
    private Integer fromPeriod;
    /**
     * 结束会计期间，格式为 yyyyMM
     */
    @TableField("to_period")
    private Integer toPeriod;
    /**
     * 配置名称
     * 冗余 {@link FmsIncomeStatementConfigDO#getName()}
     */
    @TableField("name")
    private String name;
    /**
     * 行次
     * 冗余 {@link FmsIncomeStatementConfigDO#getRowNo()}
     */
    @TableField("row_no")
    private Integer rowNo;
    /**
     * 公式
     * 冗余 {@link FmsIncomeStatementConfigDO#getFormula()}
     */
    @TableField("formula")
    private String formula;
    /**
     * 显示顺序
     * 冗余 {@link FmsIncomeStatementConfigDO#getSort()}
     */
    @TableField("sort")
    private Integer sort;
    /**
     * 是否可编辑
     * 冗余 {@link FmsIncomeStatementConfigDO#getEditable()}
     */
    @TableField("editable")
    private Boolean editable;
    /**
     * 本期金额
     */
    @TableField("current_amount")
    private BigDecimal currentAmount;
    /**
     * 本年累计金额
     */
    @TableField("year_amount")
    private BigDecimal yearAmount;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 层级
     * 冗余 {@link FmsIncomeStatementConfigDO#getLevel()}
     */
    @TableField("level")
    private Integer level;
    /**
     * 是否已结账
     */
    @TableField("settled")
    private Boolean settled;
}
