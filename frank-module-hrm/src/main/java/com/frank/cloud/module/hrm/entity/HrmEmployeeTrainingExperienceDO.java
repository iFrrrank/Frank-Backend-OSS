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
@TableName("hrm_employee_training_experience")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeTrainingExperienceDO extends BaseDO {

    /**
     * 培训经历 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 培训课程
     */
    @TableField("course")
    private String course;

    /**
     * 培训机构
     */
    @TableField("organization_name")
    private String organizationName;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 培训时长
     */
    @TableField("duration")
    private String duration;

    /**
     * 培训结果
     */
    @TableField("result")
    private String result;

    /**
     * 取得证书
     */
    @TableField("certificate_name")
    private String certificateName;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
}
