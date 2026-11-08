package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsLedgerBalanceModeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * FMS 财务参数 DO
 */
@TableName("fms_finance_parameter")
@KeySequence("fms_finance_parameter_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsFinanceParameterDO extends BaseDO {

    public static final Integer DEFAULT_LEVEL = 4;

    public static final String DEFAULT_SUBJECT_CODE_RULE = "4-2-2-2";

    public static final Integer DEFAULT_LEDGER_BALANCE_MODE = FmsLedgerBalanceModeEnum.SAME_AS_SUBJECT.getMode();
    public static final Boolean DEFAULT_VOUCHER_REVIEW_REQUIRED = false;
    public static final Boolean DEFAULT_DEFICIT_CHECK = false;
    public static final Boolean DEFAULT_ASSET_PERIOD_LOCKED = false;

    /**
     * 财务参数 Id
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
     * 科目层级
     */
    @TableField("level")
    private Integer level;
    /**
     * 科目编码规则
     */
    @TableField("subject_code_rule")
    private String subjectCodeRule;
    /**
     * 账簿余额方向模式
     */
    @TableField("ledger_balance_mode")
    private Integer ledgerBalanceMode;
    /**
     * 是否检查现金及银行存款科目赤字
     */
    @TableField("deficit_check")
    private Boolean deficitCheck;
    /**
     * 结账前是否要求凭证审核
     */
    @TableField("voucher_review_required")
    private Boolean voucherReviewRequired;
    /**
     * 生成折旧凭证后是否锁定以前期间资产卡片
     */
    @TableField("asset_period_locked")
    private Boolean assetPeriodLocked;
    /**
     * 纳税人名称
     */
    @TableField("taxpayer_name")
    private String taxpayerName;
    /**
     * 纳税人识别号
     */
    @TableField("taxpayer_number")
    private String taxpayerNumber;
}
