package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsFinanceIndicatorTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * FMS 首页财务指标 DO
 */
@TableName("fms_finance_indicator")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class FmsFinanceIndicatorDO extends BaseDO {

    /**
     * 首页财务指标 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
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
     * 枚举 {@link FmsFinanceIndicatorTypeEnum}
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
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;
}
