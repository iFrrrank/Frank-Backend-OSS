package com.frank.cloud.module.bpm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.bpm.entity.BpmFormDO;
import com.frank.cloud.module.bpm.entity.BpmProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.convert.BpmTaskConvert;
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
import com.frank.cloud.module.bpm.service.BpmFormService;
import com.frank.cloud.module.bpm.service.BpmProcessDefinitionService;
import com.frank.cloud.module.bpm.service.BpmProcessInstanceService;
import com.frank.cloud.module.bpm.service.BpmTaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.flowable.bpmn.model.UserTask;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 流程任务实例")
@RestController
@RequestMapping("/bpm/task")
@Validated
public class BpmTaskController {

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private BpmFormService formService;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmProcessDefinitionService processDefinitionService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取待办任务分页列表
     *
     * @param pageVO 待办任务分页请求
     * @return 待办任务分页列表
     */
    @GetMapping("todo-page")
    @Operation(summary = "获取 Todo 待办任务分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:task:query')")
    public CommonResult<PageResult<BpmTaskRespVO>> getTaskTodoPage(@Valid BpmTaskPageReqVO pageVO) {
        PageResult<Task> pageResult = bpmTaskService.getTaskTodoPage(getLoginUserId(), pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 拼接数据
        Map<String, ProcessInstance> processInstanceMap = processInstanceService.getProcessInstanceMap(convertSet(pageResult.getList(), Task::getProcessInstanceId));
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(processInstanceMap.values(), instance -> Long.valueOf(instance.getStartUserId())));
        Map<String, BpmProcessDefinitionInfoDO> processDefinitionInfoMap = processDefinitionService.getProcessDefinitionInfoMap(convertSet(pageResult.getList(), Task::getProcessDefinitionId));
        return success(BpmTaskConvert.INSTANCE.buildTodoTaskPage(pageResult, processInstanceMap, userMap, processDefinitionInfoMap));
    }

    /**
     * 获取 Done 已办任务分页列表
     *
     * @param pageVO 已办任务分页列请求
     * @return 已办任务分页列表
     */
    @GetMapping("done-page")
    @Operation(summary = "获取 Done 已办任务分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:task:query')")
    public CommonResult<PageResult<BpmTaskRespVO>> getTaskDonePage(@Valid BpmTaskPageReqVO pageVO) {
        PageResult<HistoricTaskInstance> pageResult = bpmTaskService.getTaskDonePage(getLoginUserId(), pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 拼接数据
        Map<String, HistoricProcessInstance> processInstanceMap = processInstanceService.getHistoricProcessInstanceMap(convertSet(pageResult.getList(), HistoricTaskInstance::getProcessInstanceId));
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(processInstanceMap.values(), instance -> Long.valueOf(instance.getStartUserId())));
        Map<String, BpmProcessDefinitionInfoDO> processDefinitionInfoMap = processDefinitionService.getProcessDefinitionInfoMap(
                convertSet(pageResult.getList(), HistoricTaskInstance::getProcessDefinitionId));
        return success(BpmTaskConvert.INSTANCE.buildTaskPage(pageResult, processInstanceMap, userMap, null, processDefinitionInfoMap));
    }

    /**
     * 获取全部任务分页列表
     *
     * @param pageVO 全部任务分页请求
     * @return 全部任务分页列表
     */
    @GetMapping("manager-page")
    @Operation(summary = "获取全部任务分页列表", description = "用于【流程任务】菜单")
    @PreAuthorize("@ss.hasPermission('bpm:task:mananger-query')")
    public CommonResult<PageResult<BpmTaskRespVO>> getTaskManagerPage(@Valid BpmTaskPageReqVO pageVO) {
        PageResult<HistoricTaskInstance> pageResult = bpmTaskService.getTaskPage(getLoginUserId(), pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 拼接数据
        Map<String, HistoricProcessInstance> processInstanceMap = processInstanceService.getHistoricProcessInstanceMap(convertSet(pageResult.getList(), HistoricTaskInstance::getProcessInstanceId));
        // 获取 User 和 Dept Map
        Set<Long> userIds = convertSet(processInstanceMap.values(), instance -> Long.valueOf(instance.getStartUserId()));
        userIds.addAll(convertSet(pageResult.getList(), task -> NumberUtils.parseLong(task.getAssignee())));
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(userIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        Map<String, BpmProcessDefinitionInfoDO> processDefinitionInfoMap = processDefinitionService.getProcessDefinitionInfoMap(
                convertSet(pageResult.getList(), HistoricTaskInstance::getProcessDefinitionId));
        return success(BpmTaskConvert.INSTANCE.buildTaskPage(pageResult, processInstanceMap, userMap, deptMap, processDefinitionInfoMap));
    }

    /**
     * 获取指定流程实例的流程任务列表
     *
     * @param processInstanceId 流程实例 Id
     * @return 流程任务列表
     */
    @GetMapping("/list-by-process-instance-id")
    @Operation(summary = "获取指定流程实例的流程任务列表", description = "包括完成的、未完成的")
    @Parameter(name = "processInstanceId", description = "流程实例 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:task:query')")
    public CommonResult<List<BpmTaskRespVO>> getTaskListByProcessInstanceId(@RequestParam("processInstanceId") String processInstanceId) {
        List<HistoricTaskInstance> taskList = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId, true);
        if (CollUtil.isEmpty(taskList)) {
            return success(Collections.emptyList());
        }

        // 拼接数据
        Set<Long> userIds = convertSetByFlatMap(taskList, task -> Stream.of(NumberUtils.parseLong(task.getAssignee()), NumberUtils.parseLong(task.getOwner())));
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(userIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 获取 Form Map
        Map<Long, BpmFormDO> formMap = formService.getFormMap(convertSet(taskList, task -> NumberUtils.parseLong(task.getFormKey())));
        return success(BpmTaskConvert.INSTANCE.buildTaskListByProcessInstanceId(taskList, formMap, userMap, deptMap));
    }

    /**
     * 审批通过流程任务
     *
     * @param reqVO 流程任务请求
     * @return 是否审批通过流程任务
     */
    @PutMapping("/approve")
    @Operation(summary = "审批通过流程任务")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> approveTask(@Valid @RequestBody BpmTaskApproveReqVO reqVO) {
        bpmTaskService.approveTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 审批驳回流程任务
     *
     * @param reqVO 流程任务请求
     * @return 是否审批驳回流程任务
     */
    @PutMapping("/reject")
    @Operation(summary = "审批驳回流程任务")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> rejectTask(@Valid @RequestBody BpmTaskRejectReqVO reqVO) {
        bpmTaskService.rejectTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 获取所有可退回的节点
     *
     * @param id 当前任务 Id
     * @return 可退回的任务节点列表
     */
    @GetMapping("/list-by-return")
    @Operation(summary = "获取所有可退回的节点", description = "用于【流程详情】的【退回】按钮")
    @Parameter(name = "taskId", description = "当前任务 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<List<BpmTaskRespVO>> getTaskListByReturn(@RequestParam("id") String id) {
        List<UserTask> userTaskList = bpmTaskService.getUserTaskListByReturn(id);
        // 只返回 id 和 name
        return success(convertList(userTaskList, userTask -> new BpmTaskRespVO().setName(userTask.getName()).setTaskDefinitionKey(userTask.getId())));
    }

    /**
     * 退回任务
     *
     * @param reqVO 退回任务请求
     * @return 退回任务是否成功
     */
    @PutMapping("/return")
    @Operation(summary = "退回任务", description = "用于【流程详情】的【退回】按钮")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> returnTask(@Valid @RequestBody BpmTaskReturnReqVO reqVO) {
        bpmTaskService.returnTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 委派任务
     *
     * @param reqVO 委派任务请求
     * @return 委派任务是否成功
     */
    @PutMapping("/delegate")
    @Operation(summary = "委派任务", description = "用于【流程详情】的【委派】按钮")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> delegateTask(@Valid @RequestBody BpmTaskDelegateReqVO reqVO) {
        bpmTaskService.delegateTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 转派任务：将流程任务分配给指定用户
     *
     * @param reqVO 转派任务请求
     * @return 转派任务是否成功
     */
    @PutMapping("/transfer")
    @Operation(summary = "转派任务", description = "用于【流程详情】的【转派】按钮")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> transferTask(@Valid @RequestBody BpmTaskTransferReqVO reqVO) {
        bpmTaskService.transferTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 任务加签
     *
     * @param reqVO 任务加签请求
     * @return 任务加签是否成功
     */
    @PutMapping("/create-sign")
    @Operation(summary = "任务加签", description = "before 前加签，after 后加签")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> createSignTask(@Valid @RequestBody BpmTaskSignCreateReqVO reqVO) {
        bpmTaskService.createSignTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 任务减签
     *
     * @param reqVO 任务减签请求
     * @return 任务减签是否成功
     */
    @DeleteMapping("/delete-sign")
    @Operation(summary = "任务减签")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> deleteSignTask(@Valid @RequestBody BpmTaskSignDeleteReqVO reqVO) {
        bpmTaskService.deleteSignTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 抄送任务
     *
     * @param reqVO 抄送任务请求
     * @return 抄送任务是否成功
     */
    @PutMapping("/copy")
    @Operation(summary = "抄送任务")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> copyTask(@Valid @RequestBody BpmTaskCopyReqVO reqVO) {
        bpmTaskService.copyTask(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 撤回任务
     *
     * @param taskId 任务 Id
     * @return 撤回任务是否成功
     */
    @PutMapping("/withdraw")
    @Operation(summary = "撤回任务")
    @PreAuthorize("@ss.hasPermission('bpm:task:update')")
    public CommonResult<Boolean> withdrawTask(@RequestParam("taskId") String taskId) {
        bpmTaskService.withdrawTask(getLoginUserId(), taskId);
        return success(true);
    }

    /**
     * 获取指定父级任务的子任务列表
     * 目前用于，减签的时候，获取子任务列表
     *
     * @param parentTaskId 父任务 Id
     * @return 流程任务列表
     */
    @GetMapping("/list-by-parent-task-id")
    @Operation(summary = "获取指定父级任务的子任务列表")
    @Parameter(name = "parentTaskId", description = "父任务 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:task:query')")
    public CommonResult<List<BpmTaskRespVO>> getTaskListByParentTaskId(@RequestParam("parentTaskId") String parentTaskId) {
        List<Task> taskList = bpmTaskService.getTaskListByParentTaskId(parentTaskId);
        if (CollUtil.isEmpty(taskList)) {
            return success(Collections.emptyList());
        }
        // 拼接数据
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSetByFlatMap(taskList,
                user -> Stream.of(NumberUtils.parseLong(user.getAssignee()), NumberUtils.parseLong(user.getOwner()))));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        return success(BpmTaskConvert.INSTANCE.buildTaskListByParentTaskId(taskList, userMap, deptMap));
    }
}
