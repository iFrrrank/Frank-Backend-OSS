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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_employee_education_experience")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeEducationExperienceDO extends BaseDO {

    /**
     * 教育经历 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 学历
     */
    @TableField("education")
    private Integer education;

    /**
     * 毕业院校
     */
    @TableField("graduate_school")
    private String graduateSchool;

    /**
     * 专业
     */
    @TableField("major")
    private String major;

    /**
     * 入学时间
     */
    @TableField("admission_time")
    private LocalDateTime admissionTime;

    /**
     * 毕业时间
     */
    @TableField("graduation_time")
    private LocalDateTime graduationTime;

    /**
     * 教学方式
     */
    @TableField("teaching_methods")
    private Integer teachingMethods;

    /**
     * 是否第一学历
     */
    @TableField("first_degree")
    private Boolean firstDegree;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
}
