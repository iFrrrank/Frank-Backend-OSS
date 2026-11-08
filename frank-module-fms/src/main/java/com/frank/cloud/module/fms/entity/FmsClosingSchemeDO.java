package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsDebitCreditDirectionEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * FMS 结账方案 DO
 */
@TableName(value = "fms_closing", autoResultMap = true)
@KeySequence("fms_closing_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsClosingSchemeDO extends BaseDO {

    /**
     * 结账方案 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 结账名称
     */
    @TableField("name")
    private String name;
    /**
     * 是否期末结转
     */
    @TableField("period_end")
    private Boolean periodEnd;
    /**
     * 科目 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("subject_id")
    private Long subjectId;
    /**
     * 取数规则
     * 枚举 {@link com.frank.cloud.module.enums.FmsFormulaRuleEnum}
     */
    @TableField("formula_rule")
    private Integer formulaRule;
    /**
     * 取数时间类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsClosingTimeTypeEnum}
     */
    @TableField("time_type")
    private Integer timeType;
    /**
     * 凭证字编号
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsVoucherWordDO#getId()}
     */
    @TableField("voucher_word_id")
    private Long voucherWordId;
    /**
     * 凭证摘要
     */
    @TableField("digest")
    private String digest;
    /**
     * 结转凭证类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsClosingVoucherTypeEnum}
     */
    @TableField("voucher_type")
    private Integer voucherType;
    /**
     * “以前年度损益调整”科目
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("prior_year_adjustment_subject_id")
    private Long priorYearAdjustmentSubjectId;
    /**
     * “以前年度损益调整”科目的结转科目
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("adjustment_closing_subject_id")
    private Long adjustmentClosingSubjectId;
    /**
     * 其他损益科目的结转科目
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("other_closing_subject_id")
    private Long otherClosingSubjectId;
    /**
     * 是否按余额反向结转
     */
    @TableField("reverse_balance")
    private Boolean reverseBalance;
    /**
     * 类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsClosingTypeEnum}
     */
    @TableField("type")
    private Integer type;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 结转损益日期，最大31，超过31默认最后一天
     */
    @TableField("closing_day")
    private Integer closingDay;
    /**
     * 结转科目规则数组
     */
    @TableField(value = "subject_rules", typeHandler = JacksonTypeHandler.class)
    private List<SubjectRule> subjectRules;

    /**
     * 结转科目规则
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SubjectRule {

        /**
         * 科目 Id
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
         */
        private Long subjectId;
        /**
         * 科目编码快照
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getCode()}
         */
        private String subjectCode;
        /**
         * 摘要
         */
        private String digest;
        /**
         * 借贷方向
         * <p>
         * 枚举 {@link FmsDebitCreditDirectionEnum}
         */
        private Integer direction;
        /**
         * 金额比例，取值范围 0 至 100
         */
        private BigDecimal amountRatio;
    }
}
