package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmProcessInstanceCopyDO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstanceCopyPageReqVO;
import org.flowable.bpmn.model.FlowNode;

import java.util.Collection;

public interface BpmProcessInstanceCopyService {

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
     * 【管理员】流程实例的抄送
     *
     * @param userIds 抄送的用户 Id
     * @param reason  抄送意见
     * @param taskId  流程任务 Id
     */
    void createProcessInstanceCopy(Collection<Long> userIds, String reason, String taskId);

    /**
     * 删除抄送流程
     *
     * @param processInstanceId 流程实例 Id
     */
    void deleteProcessInstanceCopy(String processInstanceId);

    /**
     * 获取抄送流程分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 抄送流程分页请求
     * @return 抄送流程分页列表
     */
    PageResult<BpmProcessInstanceCopyDO> getProcessInstanceCopyPage(Long userId, BpmProcessInstanceCopyPageReqVO pageReqVO);
}
