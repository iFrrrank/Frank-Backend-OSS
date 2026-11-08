package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

// TODO DONE @AI：DO 字段注释、枚举引用和状态字段已对齐 FMS 现有 DO 风格。

/**
 * FMS 首页财务指标 DO
 */
@TableName("fms_finance_indicator")
@KeySequence("fms_finance_indicator_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FmsFinanceIndicatorDO extends BaseDO {

    // TODO DONE @AI：报表类型常量已迁移到 FmsFinanceIndicatorTypeEnum。
    /**
     * 首页财务指标 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 指标名称
     */
    @TableField("name")
    private String name;
    /**
     * 指标编码
     */
    @TableField("code")
    private String code;
    /**
     * 取数报表类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsFinanceIndicatorTypeEnum}
     */
    @TableField("type")
    private Integer type;
    /**
     * 指标公式，支持报表行次公式或科目公式 JSON
     */
    @TableField("formula")
    private String formula;
    /**
     * 展示顺序
     */
    @TableField("sort")
    private Integer sort;
    /**
     * 状态
     * 枚举 {@link com.frank.cloud.framework.common.enums.CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;
}
