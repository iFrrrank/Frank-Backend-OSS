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
@TableName("hrm_employee_change_record")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeChangeRecordDO extends BaseDO {

    /**
     * 异动记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 异动类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 异动原因
     */
    @TableField("reason")
    private Integer reason;

    /**
     * 原部门 Id
     */
    @TableField("old_dept_id")
    private Long oldDeptId;

    /**
     * 新部门 Id
     */
    @TableField("new_dept_id")
    private Long newDeptId;

    /**
     * 原岗位
     */
    @TableField("old_post_name")
    private String oldPostName;

    /**
     * 新岗位
     */
    @TableField("new_post_name")
    private String newPostName;

    /**
     * 原职级
     */
    @TableField("old_post_level")
    private String oldPostLevel;

    /**
     * 新职级
     */
    @TableField("new_post_level")
    private String newPostLevel;

    /**
     * 原工作地点
     */
    @TableField("old_work_address")
    private String oldWorkAddress;

    /**
     * 新工作地点
     */
    @TableField("new_work_address")
    private String newWorkAddress;

    /**
     * 原直属上级
     */
    @TableField("old_leader_employee_id")
    private Long oldLeaderEmployeeId;

    /**
     * 新直属上级
     */
    @TableField("new_leader_employee_id")
    private Long newLeaderEmployeeId;

    /**
     * 试用期（月）
     */
    @TableField("probation")
    private Integer probation;

    /**
     * 计划生效时间
     */
    @TableField("effect_time")
    private LocalDateTime effectTime;

    /**
     * 实际生效时间
     */
    @TableField("applied_time")
    private LocalDateTime appliedTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
