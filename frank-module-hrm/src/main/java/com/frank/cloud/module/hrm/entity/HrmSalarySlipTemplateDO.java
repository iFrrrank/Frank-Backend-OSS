package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_salary_slip_template")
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
     */
    @TableField("options")
    private String options;
}
