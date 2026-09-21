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
@TableName("hrm_salary_change_template")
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
    @TableField("options")
    private String options;
}
