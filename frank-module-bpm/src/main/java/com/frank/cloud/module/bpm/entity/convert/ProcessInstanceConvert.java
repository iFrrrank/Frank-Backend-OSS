package com.frank.cloud.module.bpm.entity.convert;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.collection.SetUtils;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.ApprovalDetailRespVO;
import com.frank.cloud.module.bpm.entity.vo.ModelMetaInfoVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessDefinitionRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceBpmnModelViewRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessPrintDataRespVO;
import com.frank.cloud.module.bpm.entity.vo.SimpleModelNodeVO;
import com.frank.cloud.module.bpm.entity.vo.TaskRespVO;
import com.frank.cloud.module.bpm.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.bpm.framework.flowable.core.enums.BpmnVariableConstants;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import com.frank.cloud.module.bpm.framework.flowable.core.util.FlowableUtils;
import com.frank.cloud.module.enums.BpmTaskStatusEnum;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.task.api.Task;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Mapper
public interface ProcessInstanceConvert {

    ProcessInstanceConvert INSTANCE = Mappers.getMapper(ProcessInstanceConvert.class);

    default PageResult<ProcessInstanceRespVO> buildProcessInstancePage(PageResult<HistoricProcessInstance> pageResult, Map<String, ProcessDefinition> processDefinitionMap,
                                                                       Map<String, CategoryDO> categoryMap, Map<String, List<Task>> taskMap, Map<Long, AdminUserRespDTO> userMap,
                                                                       Map<Long, DeptRespDTO> deptMap, Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap) {
        PageResult<ProcessInstanceRespVO> vpPageResult = BeanUtils.toBean(pageResult, ProcessInstanceRespVO.class);
        for (int i = 0; i < pageResult.getList().size(); i++) {
            ProcessInstanceRespVO respVO = vpPageResult.getList().get(i);
            respVO.setStatus(FlowableUtils.getProcessInstanceStatus(pageResult.getList().get(i)));
            MapUtils.findAndThen(processDefinitionMap, respVO.getProcessDefinitionId(), processDefinition -> respVO.setCategory(processDefinition.getCategory())
                    .setProcessDefinition(BeanUtils.toBean(processDefinition, ProcessDefinitionRespVO.class)));
            MapUtils.findAndThen(categoryMap, respVO.getCategory(), category -> respVO.setCategoryName(category.getName()));
            respVO.setTasks(BeanUtils.toBean(taskMap.get(respVO.getId()), ProcessInstanceRespVO.Task.class));
            // user
            if (userMap != null) {
                AdminUserRespDTO startUser = userMap.get(NumberUtils.parseLong(pageResult.getList().get(i).getStartUserId()));
                if (startUser != null) {
                    respVO.setStartUser(BeanUtils.toBean(startUser, UserSimpleBaseVO.class));
                    MapUtils.findAndThen(deptMap, startUser.getDeptId(), dept -> respVO.getStartUser().setDeptName(dept.getName()));
                }
                if (CollUtil.isNotEmpty(respVO.getTasks())) {
                    respVO.getTasks().forEach(task -> {
                        AdminUserRespDTO assigneeUser = userMap.get(task.getAssignee());
                        if (assigneeUser != null) {
                            task.setAssigneeUser(BeanUtils.toBean(assigneeUser, UserSimpleBaseVO.class));
                            MapUtils.findAndThen(deptMap, assigneeUser.getDeptId(), dept -> task.getAssigneeUser().setDeptName(dept.getName()));
                        }
                    });
                }
            }
            // 摘要
            respVO.setSummary(FlowableUtils.getSummary(processDefinitionInfoMap.get(respVO.getProcessDefinitionId()), pageResult.getList().get(i).getProcessVariables()));
            // 表单
            respVO.setFormVariables(pageResult.getList().get(i).getProcessVariables());
        }
        return vpPageResult;
    }

    default ApprovalDetailRespVO buildApprovalDetail(BpmnModel bpmnModel, ProcessDefinition processDefinition,
                                                     ProcessDefinitionInfoDO processDefinitionInfo, HistoricProcessInstance processInstance, Integer processInstanceStatus,
                                                     List<ApprovalDetailRespVO.ActivityNode> activityNodes, TaskRespVO todoTask,
                                                     Map<String, String> formFieldsPermission, Map<Long, AdminUserRespDTO> userMap, Map<Long, DeptRespDTO> deptMap) {
        // 1.1 流程实例
        ProcessInstanceRespVO processInstanceResp = null;
        if (processInstance != null) {
            AdminUserRespDTO startUser = userMap.get(NumberUtils.parseLong(processInstance.getStartUserId()));
            DeptRespDTO dept = startUser != null ? deptMap.get(startUser.getDeptId()) : null;
            processInstanceResp = buildProcessInstance(processInstance, null, null, startUser, dept);
        }

        // 1.2 流程定义
        ProcessDefinitionRespVO definitionResp = ProcessDefinitionConvert.INSTANCE.buildProcessDefinition(processDefinition, null, processDefinitionInfo, null, null, bpmnModel);

        // 1.3 流程节点
        activityNodes.forEach(approveNode -> {
            if (approveNode.getTasks() != null) {
                approveNode.getTasks().forEach(task -> {
                    task.setAssigneeUser(buildUser(task.getAssignee(), userMap, deptMap));
                    task.setOwnerUser(buildUser(task.getOwner(), userMap, deptMap));
                });
            }
            approveNode.setCandidateUsers(convertList(approveNode.getCandidateUserIds(), userId -> buildUser(userId, userMap, deptMap)));
        });

        // 1.4 待办任务
        if (todoTask != null) {
            todoTask.setAssigneeUser(buildUser(todoTask.getAssignee(), userMap, deptMap));
            todoTask.setOwnerUser(buildUser(todoTask.getOwner(), userMap, deptMap));
            if (CollUtil.isNotEmpty(todoTask.getChildren())) {
                todoTask.getChildren().forEach(childTask -> {
                    childTask.setAssigneeUser(buildUser(childTask.getAssignee(), userMap, deptMap));
                    childTask.setOwnerUser(buildUser(childTask.getOwner(), userMap, deptMap));
                });
            }
        }

        // 2. 拼接起来
        return new ApprovalDetailRespVO().setStatus(processInstanceStatus).setProcessDefinition(definitionResp)
                .setProcessInstance(processInstanceResp).setFormFieldsPermission(formFieldsPermission)
                .setTodoTask(todoTask).setActivityNodes(activityNodes);
    }

    default ProcessInstanceRespVO buildProcessInstance(HistoricProcessInstance processInstance, ProcessDefinition processDefinition,
                                                       ProcessDefinitionInfoDO processDefinitionInfo, AdminUserRespDTO startUser, DeptRespDTO dept) {
        ProcessInstanceRespVO respVO = BeanUtils.toBean(processInstance, ProcessInstanceRespVO.class);
        respVO.setStatus(FlowableUtils.getProcessInstanceStatus(processInstance)).setFormVariables(FlowableUtils.getProcessInstanceFormVariable(processInstance));
        // definition
        respVO.setProcessDefinition(BeanUtils.toBean(processDefinition, ProcessDefinitionRespVO.class));
        copyTo(processDefinitionInfo, respVO.getProcessDefinition());
        // user
        if (startUser != null) {
            respVO.setStartUser(BeanUtils.toBean(startUser, UserSimpleBaseVO.class));
            if (dept != null) {
                respVO.getStartUser().setDeptName(dept.getName());
            }
        }
        return respVO;
    }

    @Mapping(source = "from.id", target = "to.id", ignore = true)
    void copyTo(ProcessDefinitionInfoDO from, @MappingTarget ProcessDefinitionRespVO to);

    default UserSimpleBaseVO buildUser(String userIdStr, Map<Long, AdminUserRespDTO> userMap, Map<Long, DeptRespDTO> deptMap) {
        if (StrUtil.isEmpty(userIdStr)) {
            return null;
        }
        Long userId = NumberUtils.parseLong(userIdStr);
        return buildUser(userId, userMap, deptMap);
    }

    default UserSimpleBaseVO buildUser(Long userId, Map<Long, AdminUserRespDTO> userMap, Map<Long, DeptRespDTO> deptMap) {
        if (userId == null) {
            return null;
        }
        AdminUserRespDTO user = userMap.get(userId);
        if (user == null) {
            return null;
        }
        UserSimpleBaseVO userVO = BeanUtils.toBean(user, UserSimpleBaseVO.class);
        DeptRespDTO dept = user.getDeptId() != null ? deptMap.get(user.getDeptId()) : null;
        if (dept != null) {
            userVO.setDeptName(dept.getName());
        }
        return userVO;
    }

    default ApprovalDetailRespVO.ActivityNodeTask buildApprovalTaskInfo(HistoricTaskInstance task) {
        if (task == null) {
            return null;
        }
        return BeanUtils.toBean(task, ApprovalDetailRespVO.ActivityNodeTask.class)
                .setStatus(FlowableUtils.getTaskStatus(task)).setReason(FlowableUtils.getTaskReason(task))
                .setSignPicUrl(FlowableUtils.getTaskSignPicUrl(task));
    }

    default Set<Long> parseUserIds(HistoricProcessInstance processInstance, List<ApprovalDetailRespVO.ActivityNode> activityNodes, TaskRespVO todoTask) {
        Set<Long> userIds = new HashSet<>();
        if (processInstance != null) {
            userIds.add(NumberUtils.parseLong(processInstance.getStartUserId()));
        }
        for (ApprovalDetailRespVO.ActivityNode activityNode : activityNodes) {
            CollUtil.addAll(userIds, convertSet(activityNode.getTasks(), ApprovalDetailRespVO.ActivityNodeTask::getAssignee));
            CollUtil.addAll(userIds, convertSet(activityNode.getTasks(), ApprovalDetailRespVO.ActivityNodeTask::getOwner));
            CollUtil.addAll(userIds, activityNode.getCandidateUserIds());
        }
        if (todoTask != null) {
            CollUtil.addIfAbsent(userIds, todoTask.getAssignee());
            CollUtil.addIfAbsent(userIds, todoTask.getOwner());
            if (CollUtil.isNotEmpty(todoTask.getChildren())) {
                CollUtil.addAll(userIds, convertSet(todoTask.getChildren(), TaskRespVO::getAssignee));
                CollUtil.addAll(userIds, convertSet(todoTask.getChildren(), TaskRespVO::getOwner));
            }
        }
        return userIds;
    }

    default Set<Long> parseUserIds02(HistoricProcessInstance processInstance, List<HistoricTaskInstance> tasks) {
        Set<Long> userIds = SetUtils.asSet(Long.valueOf(processInstance.getStartUserId()));
        tasks.forEach(task -> {
            CollUtil.addIfAbsent(userIds, NumberUtils.parseLong((task.getAssignee())));
            CollUtil.addIfAbsent(userIds, NumberUtils.parseLong((task.getOwner())));
        });
        return userIds;
    }

    default ProcessInstanceBpmnModelViewRespVO buildProcessInstanceBpmnModelView(HistoricProcessInstance processInstance, List<HistoricTaskInstance> taskInstances, BpmnModel bpmnModel,
                                                                                 SimpleModelNodeVO simpleModel, Set<String> unfinishedTaskActivityIds, Set<String> finishedTaskActivityIds,
                                                                                 Set<String> finishedSequenceFlowActivityIds, Set<String> rejectTaskActivityIds, Map<Long, AdminUserRespDTO> userMap,
                                                                                 Map<Long, DeptRespDTO> deptMap) {
        ProcessInstanceBpmnModelViewRespVO respVO = new ProcessInstanceBpmnModelViewRespVO();
        // 基本信息
        respVO.setProcessInstance(BeanUtils.toBean(processInstance, ProcessInstanceRespVO.class, o -> o.setStatus(FlowableUtils.getProcessInstanceStatus(processInstance)))
                .setStartUser(buildUser(processInstance.getStartUserId(), userMap, deptMap)));
        respVO.setTasks(convertList(taskInstances, task -> BeanUtils.toBean(task, TaskRespVO.class)
                .setStatus(FlowableUtils.getTaskStatus(task)).setReason(FlowableUtils.getTaskReason(task))
                .setAssigneeUser(buildUser(task.getAssignee(), userMap, deptMap)).setOwnerUser(buildUser(task.getOwner(), userMap, deptMap))));
        respVO.setBpmnXml(BpmnModelUtils.getBpmnXml(bpmnModel));
        respVO.setSimpleModel(simpleModel);
        // 进度信息
        respVO.setUnfinishedTaskActivityIds(unfinishedTaskActivityIds).setFinishedTaskActivityIds(finishedTaskActivityIds)
                .setFinishedSequenceFlowActivityIds(finishedSequenceFlowActivityIds).setRejectedTaskActivityIds(rejectTaskActivityIds);
        return respVO;
    }

    default ProcessPrintDataRespVO buildProcessInstancePrintData(HistoricProcessInstance historicProcessInstance, ProcessDefinitionInfoDO processDefinitionInfo,
                                                                 List<HistoricTaskInstance> tasks, Map<Long, AdminUserRespDTO> userMap, UserSimpleBaseVO startUser) {
        ModelMetaInfoVO.PrintTemplateSetting printTemplateSetting = processDefinitionInfo.getPrintTemplateSetting();
        ProcessPrintDataRespVO printData = new ProcessPrintDataRespVO();
        // 打印模板是否开启
        printData.setPrintTemplateEnable(printTemplateSetting != null && Boolean.TRUE.equals(printTemplateSetting.getEnable()));
        // 流程相关数据
        ProcessInstanceRespVO processInstance = new ProcessInstanceRespVO()
                .setId(historicProcessInstance.getId()).setName(historicProcessInstance.getName())
                .setBusinessKey(historicProcessInstance.getBusinessKey())
                .setStartTime(DateUtils.of(historicProcessInstance.getStartTime()))
                .setEndTime(DateUtils.of(historicProcessInstance.getEndTime()))
                .setStartUser(startUser).setStatus(FlowableUtils.getProcessInstanceStatus(historicProcessInstance))
                .setFormVariables(historicProcessInstance.getProcessVariables())
                .setProcessDefinition(BeanUtils.toBean(processDefinitionInfo, ProcessDefinitionRespVO.class));
        printData.setProcessInstance(processInstance);
        // 审批历史
        List<ProcessPrintDataRespVO.Task> approveTasks = new ArrayList<>(tasks.size());
        tasks.forEach(item -> {
            Map<String, Object> taskLocalVariables = item.getTaskLocalVariables();
            ProcessPrintDataRespVO.Task approveTask = new ProcessPrintDataRespVO.Task();
            approveTask.setName(item.getName());
            approveTask.setId(item.getId());
            approveTask.setSignPicUrl((String) taskLocalVariables.get(BpmnVariableConstants.TASK_SIGN_PIC_URL));
            approveTask.setDescription(StrUtil.format("{} / {} / {} / {} / {}",
                    userMap.get(Long.valueOf(item.getAssignee())).getNickname(),
                    item.getName(), DateUtil.formatDateTime(item.getEndTime()),
                    BpmTaskStatusEnum.valueOf((Integer) taskLocalVariables.get(BpmnVariableConstants.TASK_VARIABLE_STATUS)).getName(),
                    taskLocalVariables.get(BpmnVariableConstants.TASK_VARIABLE_REASON)));
            approveTasks.add(approveTask);
        });
        printData.setTasks(approveTasks);
        // 自定义模板
        if (printData.getPrintTemplateEnable() && printTemplateSetting != null) {
            printData.setPrintTemplateHtml(printTemplateSetting.getTemplate());
        }
        return printData;
    }
}
