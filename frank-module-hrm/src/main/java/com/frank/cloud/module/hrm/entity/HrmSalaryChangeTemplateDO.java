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

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_salary_change_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryChangeTemplateDO extends BaseDO {

    /**
     * 调薪模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 调薪模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否默认模板
     */
    @TableField("default_status")
    private Boolean defaultStatus;

    /**
     * 可调整工资项 JSON
     */
    @TableField(value = "options", typeHandler = JacksonTypeHandler.class)
    private List<Option> options;

    /**
     * 调薪项配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Option {

        /**
         * 薪资项名称快照
         * 关联 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;

        /**
         * 薪资项编码
         * 关联 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;
    }
}
