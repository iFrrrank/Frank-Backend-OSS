package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.HrmPerformanceQuotaScoreTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceQuotaTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceScoreCalculationEnum;
import com.frank.cloud.module.enums.HrmPerformanceUpperLimitTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_performance_assessment_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentTemplateDO extends BaseDO {

    /**
     * 绩效考核指标模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 模板说明
     */
    @TableField("illustrate")
    private String illustrate;

    /**
     * 计分方式
     */
    @TableField("score_calculation")
    private Integer scoreCalculation;

    /**
     * 分数上限类型
     */
    @TableField("upper_limit_type")
    private Integer upperLimitType;

    /**
     * 分数上限
     */
    @TableField("upper_limit_score")
    private BigDecimal upperLimitScore;

    /**
     * 维度数量
     */
    @TableField("dimension_count")
    private Integer dimensionCount;

    /**
     * 指标数量
     */
    @TableField("quota_count")
    private Integer quotaCount;

    /**
     * 维度和指标 JSON
     */
    @TableField(value = "dimensions", typeHandler = JacksonTypeHandler.class)
    private List<Dimension> dimensions;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 绩效考核维度
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Dimension {

        /**
         * 维度名称
         */
        private String name;

        /**
         * 指标类型
         * 枚举 {@link HrmPerformanceQuotaTypeEnum}
         */
        private Integer quotaType;

        /**
         * 维度权重
         */
        private BigDecimal weight;

        /**
         * 备注
         */
        private String remark;

        /**
         * 是否允许员工编辑
         */
        private Boolean allowEdit;

        /**
         * 考核指标配置
         */
        private List<Quota> quotas;
    }

    /**
     * 绩效考核配置快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AssessmentConfig {

        /**
         * 模板名称
         */
        private String name;

        /**
         * 计分方式
         * 枚举 {@link HrmPerformanceScoreCalculationEnum}
         */
        private Integer scoreCalculation;

        /**
         * 分数上限类型
         * 枚举 {@link HrmPerformanceUpperLimitTypeEnum}
         */
        private Integer upperLimitType;

        /**
         * 分数上限
         */
        private BigDecimal upperLimitScore;

        /**
         * 考核维度配置
         */
        private List<Dimension> dimensions;
    }

    /**
     * 绩效考核指标
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Quota {

        /**
         * 指标名称
         */
        private String name;

        /**
         * 指标说明
         */
        private String illustrate;

        /**
         * 评分标准
         */
        private String standard;

        /**
         * 指标权重
         */
        private BigDecimal weight;

        /**
         * 评分类型
         * 枚举 {@link HrmPerformanceQuotaScoreTypeEnum}
         */
        private Integer scoreType;
    }
}
