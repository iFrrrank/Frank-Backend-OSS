package com.frank.cloud.module.bpm.entity;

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
@TableName("bpm_task_ext")
@EqualsAndHashCode(callSuper = true)
public class BpmTaskExtDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务的审批人
     */
    @TableField("assignee_user_id")
    private Long assigneeUserId;

    /**
     * 任务的名字
     */
    @TableField("name")
    private String name;

    /**
     * 任务 Id
     */
    @TableField("task_id")
    private String taskId;

    /**
     * 任务的结果
     */
    @TableField("result")
    private Byte result;

    /**
     * 审批建议
     */
    @TableField("reason")
    private String reason;

    /**
     * 任务的结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 流程实例 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 流程定义 Id
     */
    @TableField("process_definition_id")
    private String processDefinitionId;
}
