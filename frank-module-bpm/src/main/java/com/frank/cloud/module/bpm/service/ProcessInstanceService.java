package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstancePageReqVO;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.runtime.ProcessInstance;

import javax.validation.Valid;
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

    /**
     * 获取流程实例分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 流程实例分页请求
     * @return 流程实例分页列表
     */
    PageResult<HistoricProcessInstance> getProcessInstancePage(Long userId, @Valid ProcessInstancePageReqVO pageReqVO);
}
