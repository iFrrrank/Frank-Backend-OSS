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
 * FMS 资产负债表数据 DO
 */
@TableName("fms_balance_sheet_report")
@KeySequence("fms_balance_sheet_report_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsBalanceSheetReportDO extends BaseDO {

    /**
     * 资产负债表数据 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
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
     * 报表期间类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsReportPeriodTypeEnum}
     */
    @TableField("type")
    private Integer type;
    /**
     * 层级快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getLevel()}，用于保留历史期间的展示层级
     */
    @TableField("level")
    private Integer level;
    /**
     * 配置名称快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getName()}，用于保留历史期间的项目名称
     */
    @TableField("name")
    private String name;
    /**
     * 行次快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getRowNo()}，用于保留历史期间的报表行次
     */
    @TableField("row_no")
    private Integer rowNo;
    /**
     * 公式快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getFormula()}，保证历史期间报表不受后续公式调整影响
     */
    @TableField("formula")
    private String formula;
    /**
     * 备注快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getRemark()}，用于保留历史期间的备注
     */
    @TableField("remark")
    private String remark;
    /**
     * 是否可编辑快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getEditable()}，用于保留历史期间的可编辑标识
     */
    @TableField("editable")
    private Boolean editable;
    /**
     * 显示顺序快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getSort()}，用于保留历史期间的显示顺序
     */
    @TableField("sort")
    private Integer sort;
    /**
     * 期初金额
     */
    @TableField("opening_amount")
    private BigDecimal openingAmount;
    /**
     * 期末金额
     */
    @TableField("closing_amount")
    private BigDecimal closingAmount;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 是否已结账
     */
    @TableField("settled")
    private Boolean settled;
    /**
     * 行编号快照
     * 冗余 {@link FmsBalanceSheetConfigDO#getRowId()}，用于保留历史期间资产与负债项目的行配对关系
     */
    @TableField("row_id")
    private Integer rowId;
}
