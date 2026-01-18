package com.frank.cloud.module.bpm.service;

import org.flowable.bpmn.model.FlowNode;

import java.util.Collection;

public interface ProcessInstanceCopyService {

    /**
     * 【自动抄送】流程实例的抄送
     *
     * @param userIds           抄送的用户 Id
     * @param reason            抄送意见
     * @param processInstanceId 流程 Id
     * @param activityId        流程活动 Id（对应 {@link FlowNode#getId()}）
     * @param activityName      任务 Id（对应 {@link FlowNode#getName()}）
     * @param taskId            任务 Id，允许空
     */
    void createProcessInstanceCopy(Collection<Long> userIds, String reason, String processInstanceId, String activityId, String activityName, String taskId);

    /**
     * 删除抄送流程
     *
     * @param processInstanceId 流程实例 Id
     */
    void deleteProcessInstanceCopy(String processInstanceId);
}
