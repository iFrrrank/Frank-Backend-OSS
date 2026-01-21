package com.frank.cloud.module.bpm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.convert.ProcessInstanceConvert;
import com.frank.cloud.module.bpm.entity.vo.ApprovalDetailReqVO;
import com.frank.cloud.module.bpm.entity.vo.ApprovalDetailRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceBpmnModelViewRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceCancelReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceCreateReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstancePageReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessPrintDataRespVO;
import com.frank.cloud.module.bpm.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.bpm.service.BpmTaskService;
import com.frank.cloud.module.bpm.service.CategoryService;
import com.frank.cloud.module.bpm.service.ProcessDefinitionService;
import com.frank.cloud.module.bpm.service.ProcessInstanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_INSTANCE_NOT_EXISTS;

@Tag(name = "管理后台 - 流程实例")
@RestController
@RequestMapping("/bpm/process-instance")
@Validated
public class ProcessInstanceController {

    @Resource
    private ProcessInstanceService processInstanceService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private ProcessDefinitionService processDefinitionService;

    @Resource
    private CategoryService categoryService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建流程实例
     *
     * @param createReqVO 创建流程实例请求
     * @return 流程实例 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建流程实例")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<String> createProcessInstance(@Valid @RequestBody ProcessInstanceCreateReqVO createReqVO) {
        return success(processInstanceService.createProcessInstance(getLoginUserId(), createReqVO));
    }

    /**
     * 获取流程实例
     *
     * @param id 流程实例 Id
     * @return 流程实例
     */
    @GetMapping("/get")
    @Operation(summary = "获取流程实例", description = "在【流程详细】界面中，进行调用")
    @Parameter(name = "id", description = "流程实例 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<ProcessInstanceRespVO> getProcessInstance(@RequestParam("id") String id) {
        HistoricProcessInstance processInstance = processInstanceService.getHistoricProcessInstance(id);
        if (processInstance == null) {
            return success(null);
        }

        // 拼接返回
        ProcessDefinition processDefinition = processDefinitionService.getProcessDefinition(processInstance.getProcessDefinitionId());
        ProcessDefinitionInfoDO processDefinitionInfo = processDefinitionService.getProcessDefinitionInfo(processInstance.getProcessDefinitionId());
        AdminUserRespDTO startUser = adminUserApi.getUser(NumberUtils.parseLong(processInstance.getStartUserId())).getCheckedData();
        DeptRespDTO dept = null;
        if (startUser != null && startUser.getDeptId() != null) {
            dept = deptApi.getDept(startUser.getDeptId()).getCheckedData();
        }
        return success(ProcessInstanceConvert.INSTANCE.buildProcessInstance(processInstance, processDefinition, processDefinitionInfo, startUser, dept));
    }

    /**
     * 用户取消流程实例
     *
     * @param cancelReqVO 取消流程实例请求
     * @return 取消流程实例是否成功
     */
    @DeleteMapping("/cancel-by-start-user")
    @Operation(summary = "用户取消流程实例", description = "取消发起的流程")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:cancel')")
    public CommonResult<Boolean> cancelProcessInstanceByStartUser(@Valid @RequestBody ProcessInstanceCancelReqVO cancelReqVO) {
        processInstanceService.cancelProcessInstanceByStartUser(getLoginUserId(), cancelReqVO);
        return success(true);
    }

    /**
     * 管理员取消流程实例
     *
     * @param cancelReqVO 管理员取消流程实例请求
     * @return 取消流程实例是否成功
     */
    @DeleteMapping("/cancel-by-admin")
    @Operation(summary = "管理员取消流程实例", description = "管理员撤回流程")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:cancel-by-admin')")
    public CommonResult<Boolean> cancelProcessInstanceByManager(@Valid @RequestBody ProcessInstanceCancelReqVO cancelReqVO) {
        processInstanceService.cancelProcessInstanceByAdmin(getLoginUserId(), cancelReqVO);
        return success(true);
    }

    /**
     * 获取审批详情
     *
     * @param reqVO 获取审批详情请求
     * @return 审批详情
     */
    @GetMapping("/get-approval-detail")
    @Operation(summary = "获取审批详情")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<ApprovalDetailRespVO> getApprovalDetail(@Valid ApprovalDetailReqVO reqVO) {
        if (StrUtil.isNotEmpty(reqVO.getProcessVariablesStr())) {
            reqVO.setProcessVariables(JsonUtils.parseObject(reqVO.getProcessVariablesStr(), Map.class));
        }
        return success(processInstanceService.getApprovalDetail(getLoginUserId(), reqVO));
    }

    /**
     * 获取下一个执行的流程节点
     *
     * @param reqVO 审批请求
     * @return 流程节点列表
     */
    @GetMapping("/get-next-approval-nodes")
    @Operation(summary = "获取下一个执行的流程节点")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<ApprovalDetailRespVO.ActivityNode>> getNextApprovalNodes(@Valid ApprovalDetailReqVO reqVO) {
        if (StrUtil.isNotEmpty(reqVO.getProcessVariablesStr())) {
            reqVO.setProcessVariables(JsonUtils.parseObject(reqVO.getProcessVariablesStr(), Map.class));
        }
        return success(processInstanceService.getNextApprovalNodes(getLoginUserId(), reqVO));
    }

    /**
     * 获取流程实例的 BPMN 模型视图
     *
     * @param id 流程实例 Id
     * @return BPMN 模型视图
     */
    @GetMapping("/get-bpmn-model-view")
    @Operation(summary = "获取流程实例的 BPMN 模型视图", description = "在【流程详细】界面中，进行调用")
    @Parameter(name = "id", description = "流程实例 Id", required = true)
    public CommonResult<ProcessInstanceBpmnModelViewRespVO> getProcessInstanceBpmnModelView(@RequestParam(value = "id") String id) {
        return success(processInstanceService.getProcessInstanceBpmnModelView(id));
    }

    /**
     * 获取流程实例的打印数据
     *
     * @param processInstanceId 流程实例 Id
     * @return 流程实例的打印数据
     */
    @GetMapping("/get-print-data")
    @Operation(summary = "获取流程实例的打印数据")
    @Parameter(name = "id", description = "流程实例 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<ProcessPrintDataRespVO> getProcessInstancePrintData(@RequestParam("processInstanceId") String processInstanceId) {
        HistoricProcessInstance historicProcessInstance = processInstanceService.getHistoricProcessInstance(processInstanceId);
        if (historicProcessInstance == null) {
            throw exception(PROCESS_INSTANCE_NOT_EXISTS);
        }
        AdminUserRespDTO startUser = adminUserApi.getUser(Long.valueOf(historicProcessInstance.getStartUserId())).getCheckedData();
        DeptRespDTO dept = deptApi.getDept(startUser.getDeptId()).getCheckedData();
        List<HistoricTaskInstance> tasks = bpmTaskService.getFinishedTaskListByProcessInstanceIdWithoutCancel(processInstanceId);
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(tasks, item -> Long.valueOf(item.getAssignee())));
        return success(ProcessInstanceConvert.INSTANCE.buildProcessInstancePrintData(historicProcessInstance,
                processDefinitionService.getProcessDefinitionInfo(historicProcessInstance.getProcessDefinitionId()),
                tasks, userMap, new UserSimpleBaseVO().setNickname(startUser.getNickname()).setDeptName(dept.getName())));
    }

    /**
     * 获取我的实例分页列表
     *
     * @param pageReqVO 我的实例分页请求
     * @return 我的实例分页列表
     */
    @GetMapping("/my-page")
    @Operation(summary = "获取我的实例分页列表", description = "在【我的流程】菜单中，进行调用")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<ProcessInstanceRespVO>> getProcessInstanceMyPage(@Valid ProcessInstancePageReqVO pageReqVO) {
        PageResult<HistoricProcessInstance> pageResult = processInstanceService.getProcessInstancePage(getLoginUserId(), pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接返回
        Map<String, List<Task>> taskMap = bpmTaskService.getTaskMapByProcessInstanceIds(convertList(pageResult.getList(), HistoricProcessInstance::getId));
        Map<String, ProcessDefinition> processDefinitionMap = processDefinitionService.getProcessDefinitionMap(convertSet(pageResult.getList(), HistoricProcessInstance::getProcessDefinitionId));
        Map<String, CategoryDO> categoryMap = categoryService.getCategoryMap(convertSet(processDefinitionMap.values(), ProcessDefinition::getCategory));
        Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap = processDefinitionService.getProcessDefinitionInfoMap(
                convertSet(pageResult.getList(), HistoricProcessInstance::getProcessDefinitionId));
        Set<Long> userIds = convertSet(pageResult.getList(), processInstance -> NumberUtils.parseLong(processInstance.getStartUserId()));
        userIds.addAll(convertSetByFlatMap(taskMap.values(), tasks -> tasks.stream().map(Task::getAssignee).filter(StrUtil::isNotBlank).map(Long::parseLong)));
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(userIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        return success(ProcessInstanceConvert.INSTANCE.buildProcessInstancePage(pageResult, processDefinitionMap, categoryMap, taskMap, userMap, deptMap, processDefinitionInfoMap));
    }

    /**
     * 获取管理流程实例的分页列表
     *
     * @param pageReqVO 管理流程实例的分页请求
     * @return 管理流程实例的分页列表
     */
    @GetMapping("/manager-page")
    @Operation(summary = "获取管理流程实例的分页列表", description = "在【流程实例】菜单中，进行调用")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:manager-query')")
    public CommonResult<PageResult<ProcessInstanceRespVO>> getProcessInstanceManagerPage(@Valid ProcessInstancePageReqVO pageReqVO) {
        PageResult<HistoricProcessInstance> pageResult = processInstanceService.getProcessInstancePage(null, pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接返回
        Map<String, List<Task>> taskMap = bpmTaskService.getTaskMapByProcessInstanceIds(convertList(pageResult.getList(), HistoricProcessInstance::getId));
        Map<String, ProcessDefinition> processDefinitionMap = processDefinitionService.getProcessDefinitionMap(convertSet(pageResult.getList(), HistoricProcessInstance::getProcessDefinitionId));
        Map<String, CategoryDO> categoryMap = categoryService.getCategoryMap(convertSet(processDefinitionMap.values(), ProcessDefinition::getCategory));
        // 发起人信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(pageResult.getList(), processInstance -> NumberUtils.parseLong(processInstance.getStartUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap = processDefinitionService.getProcessDefinitionInfoMap(
                convertSet(pageResult.getList(), HistoricProcessInstance::getProcessDefinitionId));
        return success(ProcessInstanceConvert.INSTANCE.buildProcessInstancePage(pageResult, processDefinitionMap, categoryMap, taskMap, userMap, deptMap, processDefinitionInfoMap));
    }
}
