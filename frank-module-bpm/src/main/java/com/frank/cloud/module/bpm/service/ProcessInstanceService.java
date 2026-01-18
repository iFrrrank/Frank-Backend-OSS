package com.frank.cloud.module.bpm.service;

import org.flowable.engine.runtime.ProcessInstance;

import java.util.Map;

public interface ProcessInstanceService {

    /**
     * 获取流程实例
     *
     * @param id 流程实例 Id
     * @return 流程实例
     */
    ProcessInstance getProcessInstance(String id);

    /**
     * 更新 ProcessInstance 变量
     *
     * @param id        流程 Id
     * @param variables 流程变量
     */
    void updateProcessInstanceVariables(String id, Map<String, Object> variables);
}
