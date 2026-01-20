package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import org.flowable.task.api.Task;

import java.util.List;
import java.util.Map;

public interface BpmTaskService {

    /**
     * 获取流程任务 Map
     *
     * @param processInstanceIds 流程实例 Ids
     * @return 流程任务 Map
     */
    default Map<String, List<Task>> getTaskMapByProcessInstanceIds(List<String> processInstanceIds) {
        return CollectionUtils.convertMultiMap(getTasksByProcessInstanceIds(processInstanceIds), Task::getProcessInstanceId);
    }

    /**
     * 获取流程任务列表
     *
     * @param processInstanceIds 流程实例 Ids
     * @return 流程任务列表
     */
    List<Task> getTasksByProcessInstanceIds(List<String> processInstanceIds);
}
