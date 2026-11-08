package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * FMS 科目期初余额 DO
 */
@TableName(value = "fms_initial_balance", autoResultMap = true)
@KeySequence("fms_initial_balance_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsInitialBalanceDO extends BaseDO {

    /**
     * 期初余额 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 科目 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("subject_id")
    private Long subjectId;
    /**
     * 是否启用辅助核算
     */
    @TableField("auxiliary_accounting")
    private Boolean auxiliaryAccounting;
    /**
     * 期初金额
     */
    @TableField("opening_amount")
    private BigDecimal openingAmount;
    /**
     * 期初数量
     */
    @TableField("opening_quantity")
    private BigDecimal openingQuantity;
    /**
     * 本年累计借方金额
     */
    @TableField("year_debit_amount")
    private BigDecimal yearDebitAmount;
    /**
     * 本年累计借方数量
     */
    @TableField("year_debit_quantity")
    private BigDecimal yearDebitQuantity;
    /**
     * 本年累计贷方金额
     */
    @TableField("year_credit_amount")
    private BigDecimal yearCreditAmount;
    /**
     * 本年累计贷方数量
     */
    @TableField("year_credit_quantity")
    private BigDecimal yearCreditQuantity;
    /**
     * 年初金额
     */
    @TableField("year_opening_amount")
    private BigDecimal yearOpeningAmount;
    /**
     * 年初数量
     */
    @TableField("year_opening_quantity")
    private BigDecimal yearOpeningQuantity;
    /**
     * 实际损益发生额
     */
    @TableField("profit_loss_amount")
    private BigDecimal profitLossAmount;
    /**
     * 实际损益发生数量
     */
    @TableField("profit_loss_quantity")
    private BigDecimal profitLossQuantity;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 辅助核算余额数组
     */
    @TableField(value = "assist_balances", typeHandler = JacksonTypeHandler.class)
    private List<AssistBalance> assistBalances;

    /**
     * 辅助核算余额
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AssistBalance {

        /**
         * 辅助核算组合编号
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsAuxiliaryCombinationDO#getId()}
         */
        private Long assistCombinationId;
        /**
         * 辅助核算项目数组
         */
        private List<AuxiliaryItem> auxiliaries;
        /**
         * 期初金额
         */
        private BigDecimal openingAmount;
        /**
         * 期初数量
         */
        private BigDecimal openingQuantity;
        /**
         * 本年累计借方金额
         */
        private BigDecimal yearDebitAmount;
        /**
         * 本年累计借方数量
         */
        private BigDecimal yearDebitQuantity;
        /**
         * 本年累计贷方金额
         */
        private BigDecimal yearCreditAmount;
        /**
         * 本年累计贷方数量
         */
        private BigDecimal yearCreditQuantity;
        /**
         * 年初金额
         */
        private BigDecimal yearOpeningAmount;
        /**
         * 年初数量
         */
        private BigDecimal yearOpeningQuantity;
        /**
         * 实际损益发生额
         */
        private BigDecimal profitLossAmount;
        /**
         * 实际损益发生数量
         */
        private BigDecimal profitLossQuantity;
    }

    /**
     * 辅助核算项目
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuxiliaryItem {

        /**
         * 辅助核算类别
         * <p>
         * 枚举 {@link com.frank.cloud.module.enums.FmsAuxiliaryTypeEnum}
         */
        private Integer type;
        /**
         * 辅助核算类别 Id
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO#getId()}
         */
        private Long typeId;
        /**
         * 辅助核算项目编号
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsAuxiliaryItemDO#getId()}
         */
        private Long itemId;
        /**
         * 辅助核算项目名称快照
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsAuxiliaryItemDO#getName()}
         */
        private String name;
    }
}
