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

@Data
@ToString
@Accessors(chain = true)
@TableName("bpm_process_instance_copy")
@EqualsAndHashCode(callSuper = true)
public class ProcessInstanceCopyDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id，被抄送人
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 发起流程的用户 Id
     */
    @TableField("start_user_id")
    private Long startUserId;

    /**
     * 流程实例 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;

    /**
     * 流程实例的名字
     */
    @TableField("process_instance_name")
    private String processInstanceName;

    /**
     * 流程定义的分类
     */
    @TableField("category")
    private String category;

    /**
     * 发起抄送的任务 Id
     */
    @TableField("task_id")
    private String taskId;

    /**
     * 任务的名字
     */
    @TableField("task_name")
    private String taskName;
}
