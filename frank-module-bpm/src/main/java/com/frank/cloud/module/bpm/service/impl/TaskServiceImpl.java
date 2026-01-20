package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.bpm.service.BpmTaskService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class TaskServiceImpl implements BpmTaskService {

    @Resource
    private TaskService taskService;

    /**
     * 获取流程任务列表
     *
     * @param processInstanceIds 流程实例 Ids
     * @return 流程任务列表
     */
    @Override
    public List<Task> getTasksByProcessInstanceIds(List<String> processInstanceIds) {
        if (CollUtil.isEmpty(processInstanceIds)) {
            return Collections.emptyList();
        }
        return taskService.createTaskQuery().processInstanceIdIn(processInstanceIds).list();
    }
}
