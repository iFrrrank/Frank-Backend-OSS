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
@TableName("hrm_performance_result_template")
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
    @TableField("levels")
    private String levels;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;
}
