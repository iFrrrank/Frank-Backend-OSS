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

import java.math.BigDecimal;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_performance_assessment_dimension")
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentDimensionDO extends BaseDO {

    /**
     * 员工绩效考核维度 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工绩效考核 Id
     */
    @TableField("assessment_id")
    private Long assessmentId;

    /**
     * 维度名称
     */
    @TableField("name")
    private String name;

    /**
     * 指标类型
     */
    @TableField("quota_type")
    private Integer quotaType;

    /**
     * 维度权重
     */
    @TableField("weight")
    private BigDecimal weight;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 是否允许员工编辑指标
     */
    @TableField("allow_edit")
    private Boolean allowEdit;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;
}
