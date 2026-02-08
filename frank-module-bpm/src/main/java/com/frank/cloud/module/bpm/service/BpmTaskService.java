package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskApproveReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskCopyReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskDelegateReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskRejectReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskRespVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskReturnReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskSignCreateReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskSignDeleteReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmTaskTransferReqVO;
import org.flowable.bpmn.model.UserTask;
import org.flowable.engine.history.HistoricActivityInstance;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskInfo;
import org.flowable.task.api.history.HistoricTaskInstance;

import javax.validation.Valid;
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

    /**
     * 获取指定流程实例的活动实例列表
     *
     * @param processInstanceId 流程实例 Id
     * @return 活动实例列表
     */
    List<HistoricActivityInstance> getActivityListByProcessInstanceId(String processInstanceId);

    /**
     * 获取指定流程实例的流程任务列表，包括所有状态的
     *
     * @param processInstanceId 流程实例 Id
     * @param asc               是否升序排列
     * @return 流程任务列表
     */
    List<HistoricTaskInstance> getTaskListByProcessInstanceId(String processInstanceId, Boolean asc);

    /**
     * 获取任务
     *
     * @param id 任务 Id
     * @return 任务
     */
    Task getTask(String id);

    /**
     * 获取用户（待办）的任务：
     * 1. 根据 taskId 查询待办任务
     * 2. 如果任务不存在（或者已审核），获取指定流程下，首个需要处理任务
     *
     * @param userId            用户 Id
     * @param taskId            任务 Id
     * @param processInstanceId 流程实例 Id
     * @return 待办任务
     */
    BpmTaskRespVO getTodoTask(Long userId, String taskId, String processInstanceId);

    /**
     * 获取指定任务的子任务列表（多层）
     *
     * @param parentTaskId 父任务 Id
     * @param tasks        任务列表
     * @return 子任务列表
     */
    <T extends TaskInfo> List<T> getAllChildrenTaskListByParentTaskId(String parentTaskId, List<T> tasks);

    /**
     * 获取历史任务
     *
     * @param id 任务 Id
     * @return 历史任务
     */
    HistoricTaskInstance getHistoricTask(String id);

    /**
     * 将指定流程实例中的【进行中】的流程任务移动到结束节点
     *
     * @param processInstanceId 流程实例 Id
     * @param reason            取消原因
     */
    void moveTaskToEnd(String processInstanceId, String reason);

    /**
     * 获取正在进行中的任务列表
     *
     * @param processInstanceId 流程实例 Id，不允许为空
     * @param assigned          是否分配了审批人，允许空
     * @param taskDefineKey     任务定义 Key，允许空
     * @return 正在进行中的任务列表
     */
    List<Task> getRunningTaskListByProcessInstanceId(String processInstanceId, Boolean assigned, String taskDefineKey);

    /**
     * 处理 Task 取消事件，目前是更新它的状态为已取消
     *
     * @param taskId 任务 Id
     */
    void processTaskCanceled(String taskId);

    /**
     * 拒绝流程任务
     *
     * @param userId 用户 Id
     * @param reqVO  拒绝流程任务请求
     */
    void rejectTask(Long userId, @Valid BpmTaskRejectReqVO reqVO);

    /**
     * 校验流程任务是否存在，并且是否是分配给自己的任务
     *
     * @param userId 用户 Id
     * @param taskId 流程任务 Id
     */
    Task validateTask(Long userId, String taskId);

    /**
     * 将任务退回到指定的 targetDefinitionKey 位置
     *
     * @param userId 用户 Id
     * @param reqVO  退回的任务 Key 和当前所在的任务 Id
     */
    void returnTask(Long userId, BpmTaskReturnReqVO reqVO);

    /**
     * 获取指定流程实例的已完成的流程任务列表，不包含取消状态
     *
     * @param processInstanceId 流程实例 Id
     * @return 流程任务列表
     */
    List<HistoricTaskInstance> getFinishedTaskListByProcessInstanceIdWithoutCancel(String processInstanceId);

    /**
     * 获取待办任务分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 待办任务分页请求
     * @return 待办任务分页列表
     */
    PageResult<Task> getTaskTodoPage(Long userId, BpmTaskPageReqVO pageReqVO);

    /**
     * 获取 Done 已办任务分页列表
     *
     * @param userId 用户 Id
     * @param pageVO 已办任务分页列请求
     * @return 已办任务分页列表
     */
    PageResult<HistoricTaskInstance> getTaskDonePage(Long userId, @Valid BpmTaskPageReqVO pageVO);

    /**
     * 获取全部任务分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 全部任务分页请求
     * @return 全部任务分页列表
     */
    PageResult<HistoricTaskInstance> getTaskPage(Long userId, BpmTaskPageReqVO pageReqVO);

    /**
     * 审批通过流程任务
     *
     * @param userId 用户 Id
     * @param reqVO  流程任务请求
     */
    void approveTask(Long userId, @Valid BpmTaskApproveReqVO reqVO);

    /**
     * 获取指定任务的子任务列表
     *
     * @param parentTaskId 父任务 Id
     * @return 子任务列表
     */
    List<Task> getTaskListByParentTaskId(String parentTaskId);

    /**
     * 获取当前任务的可退回的任务集合
     *
     * @param id 当前任务 Id
     * @return 可退回的任务节点列表
     */
    List<UserTask> getUserTaskListByReturn(String id);

    /**
     * 将指定任务委派给其他人处理，等接收人处理后再回到原审批人手中审批
     *
     * @param userId 用户 Id
     * @param reqVO  委派任务请求
     */
    void delegateTask(Long userId, @Valid BpmTaskDelegateReqVO reqVO);

    /**
     * 转派任务：将流程任务分配给指定用户
     *
     * @param userId 用户 Id
     * @param reqVO  分配请求
     */
    void transferTask(Long userId, @Valid BpmTaskTransferReqVO reqVO);

    /**
     * 任务加签
     *
     * @param userId 用户 Id
     * @param reqVO  任务加签请求
     */
    void createSignTask(Long userId, @Valid BpmTaskSignCreateReqVO reqVO);

    /**
     * 任务减签
     *
     * @param userId 用户 Id
     * @param reqVO  任务减签是否成功
     */
    void deleteSignTask(Long userId, @Valid BpmTaskSignDeleteReqVO reqVO);

    /**
     * 抄送任务
     *
     * @param userId 用户 Id
     * @param reqVO  抄送任务请求
     */
    void copyTask(Long userId, @Valid BpmTaskCopyReqVO reqVO);

    /**
     * 撤回任务
     *
     * @param userId 用户 Id
     * @param taskId 任务 Id
     */
    void withdrawTask(Long userId, String taskId);
}
