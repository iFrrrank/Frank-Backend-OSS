package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.HrmSalarySlipTemplateOptionTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_slip_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalarySlipTemplateDO extends BaseDO {

    /**
     * 工资条模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 工资条模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否默认模板
     */
    @TableField("default_status")
    private Boolean defaultStatus;

    /**
     * 是否隐藏空项
     */
    @TableField("hide_empty")
    private Boolean hideEmpty;

    /**
     * 工资条模板项 JSON
     * 模板项随工资条模板整体维护，通过 {@link Option#getChildren()} 表达父子关系
     */
    @TableField(value = "options", typeHandler = JacksonTypeHandler.class)
    private List<Option> options;

    /**
     * 工资条模板项
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Option {

        /**
         * 名称
         * 关联 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;

        /**
         * 类型
         * 枚举 {@link HrmSalarySlipTemplateOptionTypeEnum}
         */
        private Integer type;

        /**
         * 薪资项编码
         * 关联 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;

        /**
         * 说明
         */
        private String remark;

        /**
         * 是否隐藏
         */
        private Boolean hidden;

        /**
         * 排序
         */
        private Integer sort;

        /**
         * 子项
         */
        private List<Option> children;
    }
}
