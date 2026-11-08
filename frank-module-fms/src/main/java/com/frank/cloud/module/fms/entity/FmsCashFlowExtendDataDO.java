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
 * FMS 现金流量表扩展数据 DO
 */
@TableName("fms_cash_flow_extend_data")
@KeySequence("fms_cash_flow_extend_data_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsCashFlowExtendDataDO extends BaseDO {

    /**
     * 现金流量表扩展数据 Id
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
     * 备注
     */
    @TableField("remark")
    private String remark;
    /**
     * 现金流量表分类
     */
    @TableField("category")
    private Integer category;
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
     * 开始会计期间，格式为 yyyyMM
     */
    @TableField("from_period")
    private Integer fromPeriod;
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
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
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
     * 层级
     */
    @TableField("level")
    private Integer level;
}
