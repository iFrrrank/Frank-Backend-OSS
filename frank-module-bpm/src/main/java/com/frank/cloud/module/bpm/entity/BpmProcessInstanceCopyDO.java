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
import org.flowable.bpmn.model.FlowNode;

@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("bpm_process_instance_copy")
public class BpmProcessInstanceCopyDO extends BaseDO {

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

    /**
     * 抄送意见
     */
    private String reason;

    /**
     * 流程活动 Id
     * 冗余 {@link FlowNode#getId()}，对应 BPMN XML 节点 Id
     * 原因：用于查询抄送节点的表单字段权限。因为仿钉钉/飞书的抄送节点 (ServiceTask)，没有 taskId，只有 activityId
     */
    private String activityId;

    /**
     * 流程活动名字
     * 冗余 {@link FlowNode#getName()}
     */
    private String activityName;

    /**
     * 流程实例的流程定义 Id
     * 关联 ProcessInstance 的 processDefinitionId 属性
     */
    private String processDefinitionId;
}
