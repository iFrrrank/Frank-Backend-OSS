package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_performance_result_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceResultTemplateDO extends BaseDO {

    /**
     * 绩效结果模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 等级配置 JSON
     */
    @TableField(value = "levels", typeHandler = JacksonTypeHandler.class)
    private List<Level> levels;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 绩效结果等级
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Level {

        /**
         * 等级名称
         */
        private String name;

        /**
         * 最低分数
         */
        private BigDecimal minScore;

        /**
         * 最高分数
         */
        private BigDecimal maxScore;

        /**
         * 绩效系数
         */
        private BigDecimal coefficient;
    }
}
