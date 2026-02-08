package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmProcessInstanceCopyDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstanceCopyPageReqVO;
import com.frank.cloud.module.bpm.mapper.BpmProcessInstanceCopyMapper;
import com.frank.cloud.module.bpm.service.BpmProcessDefinitionService;
import com.frank.cloud.module.bpm.service.BpmProcessInstanceCopyService;
import com.frank.cloud.module.bpm.service.BpmProcessInstanceService;
import com.frank.cloud.module.bpm.service.BpmTaskService;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import org.flowable.bpmn.model.FlowNode;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Service
public class BpmProcessInstanceCopyServiceImpl implements BpmProcessInstanceCopyService {

    @Resource
    private BpmProcessInstanceCopyMapper processInstanceCopyMapper;

    @Resource
    @Lazy
    private BpmProcessInstanceService processInstanceService;

    @Resource
    @Lazy
    private BpmProcessDefinitionService processDefinitionService;
    @Autowired
    private BpmTaskService bpmTaskService;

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
    @Override
    public void createProcessInstanceCopy(Collection<Long> userIds, String reason, String processInstanceId, String activityId, String activityName, String taskId) {
        // 1.1 校验流程实例存在
        ProcessInstance processInstance = processInstanceService.getProcessInstance(processInstanceId);
        if (processInstance == null) {
            throw exception(ErrorCodeConstants.PROCESS_INSTANCE_NOT_EXISTS);
        }
        // 1.2 校验流程定义存在
        ProcessDefinition processDefinition = processDefinitionService.getProcessDefinition(processInstance.getProcessDefinitionId());
        if (processDefinition == null) {
            throw exception(ErrorCodeConstants.PROCESS_DEFINITION_NOT_EXISTS);
        }

        // 2. 创建抄送流程
        List<BpmProcessInstanceCopyDO> copyList = convertList(userIds, userId -> new BpmProcessInstanceCopyDO()
                .setUserId(userId).setReason(reason).setStartUserId(Long.valueOf(processInstance.getStartUserId()))
                .setProcessInstanceId(processInstanceId).setProcessInstanceName(processInstance.getName())
                .setCategory(processDefinition.getCategory()).setTaskId(taskId).setActivityId(activityId)
                .setActivityName(activityName).setProcessDefinitionId(processInstance.getProcessDefinitionId()));
        processInstanceCopyMapper.insertBatch(copyList);
    }

    /**
     * 【管理员】流程实例的抄送
     *
     * @param userIds 抄送的用户 Id
     * @param reason  抄送意见
     * @param taskId  流程任务 Id
     */
    @Override
    public void createProcessInstanceCopy(Collection<Long> userIds, String reason, String taskId) {
        Task task = bpmTaskService.getTask(taskId);
        if (ObjectUtil.isNull(task)) {
            throw exception(ErrorCodeConstants.TASK_NOT_EXISTS);
        }
        // 执行抄送
        createProcessInstanceCopy(userIds, reason, task.getProcessInstanceId(), task.getTaskDefinitionKey(), task.getId(), task.getName());
    }

    /**
     * 删除抄送流程
     *
     * @param processInstanceId 流程实例 Id
     */
    @Override
    public void deleteProcessInstanceCopy(String processInstanceId) {
        processInstanceCopyMapper.deleteByProcessInstanceId(processInstanceId);
    }

    /**
     * 获取抄送流程分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 抄送流程分页请求
     * @return 抄送流程分页列表
     */
    @Override
    public PageResult<BpmProcessInstanceCopyDO> getProcessInstanceCopyPage(Long userId, BpmProcessInstanceCopyPageReqVO pageReqVO) {
        return processInstanceCopyMapper.selectPage(userId, pageReqVO);
    }
}
