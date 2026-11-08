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

import java.math.BigDecimal;

/**
 * FMS 币别 DO
 */
@TableName("fms_currency")
@KeySequence("fms_currency_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FmsCurrencyDO extends BaseDO {

    /**
     * 币别 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 编码
     */
    @TableField("code")
    private String code;
    /**
     * 币种名称
     */
    @TableField("name")
    private String name;
    /**
     * 汇率
     */
    @TableField("exchange_rate")
    private BigDecimal exchangeRate;
    /**
     * 是否本位币
     */
    @TableField("standard")
    private Boolean standard;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
}
