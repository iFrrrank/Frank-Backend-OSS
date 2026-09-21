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
@TableName("hrm_employee_personal_note")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeePersonalNoteDO extends BaseDO {

    /**
     * 员工个人备忘 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 备忘内容
     */
    @TableField("content")
    private String content;

    /**
     * 提醒时间
     */
    @TableField("reminder_time")
    private LocalDateTime reminderTime;
}
