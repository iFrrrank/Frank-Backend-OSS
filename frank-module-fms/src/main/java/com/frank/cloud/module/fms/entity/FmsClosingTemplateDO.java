package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsClosingTimeTypeEnum;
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
 * FMS 结账模板 DO
 */
@TableName(value = "fms_closing_template", autoResultMap = true)
@KeySequence("fms_closing_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FmsClosingTemplateDO extends BaseDO {

    /**
     * 结账模板 Id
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
     * 系统预置编码
     */
    @TableField("preset_code")
    private String presetCode;
    /**
     * 模板名称
     */
    @TableField("name")
    private String name;
    /**
     * 模板分类
     * 枚举 {@link com.frank.cloud.module.enums.FmsClosingTemplateCategoryEnum}
     */
    @TableField("category")
    private Integer category;
    /**
     * 是否期末结转
     */
    @TableField("period_end")
    private Boolean periodEnd;
    /**
     * 来源科目 Id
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
     * 枚举 {@link FmsClosingTimeTypeEnum}
     */
    @TableField("time_type")
    private Integer timeType;
    /**
     * 结转科目规则数组
     */
    @TableField(value = "subject_rules", typeHandler = JacksonTypeHandler.class)
    private List<SubjectRule> subjectRules;
    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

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
