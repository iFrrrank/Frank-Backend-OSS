package com.frank.cloud.module.bpm.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.TaskRespVO;
import com.frank.cloud.module.bpm.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.FlowableUtils;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Mapper
public interface TaskConvert {

    TaskConvert INSTANCE = Mappers.getMapper(TaskConvert.class);

    default TaskRespVO buildTodoTask(Task todoTask, List<Task> childrenTasks, Map<Integer, TaskRespVO.OperationButtonSetting> buttonsSetting, FormDO form) {
        TaskRespVO taskRespVO = BeanUtils.toBean(todoTask, TaskRespVO.class)
                .setStatus(FlowableUtils.getTaskStatus(todoTask)).setReason(FlowableUtils.getTaskReason(todoTask)).setButtonsSetting(buttonsSetting)
                .setChildren(convertList(childrenTasks, childTask -> BeanUtils.toBean(childTask, TaskRespVO.class).setStatus(FlowableUtils.getTaskStatus(childTask))));
        if (form != null) {
            taskRespVO.setFormId(form.getId()).setFormName(form.getName()).setFormConf(form.getConf()).setFormFields(form.getFields());
        }
        return taskRespVO;
    }

    default PageResult<TaskRespVO> buildTodoTaskPage(PageResult<Task> pageResult, Map<String, ProcessInstance> processInstanceMap,
                                                     Map<Long, AdminUserRespDTO> userMap, Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap) {
        return BeanUtils.toBean(pageResult, TaskRespVO.class, taskVO -> {
            ProcessInstance processInstance = processInstanceMap.get(taskVO.getProcessInstanceId());
            if (processInstance == null) {
                return;
            }
            taskVO.setProcessInstance(BeanUtils.toBean(processInstance, TaskRespVO.ProcessInstance.class));
            AdminUserRespDTO startUser = userMap.get(NumberUtils.parseLong(processInstance.getStartUserId()));
            taskVO.getProcessInstance().setStartUser(BeanUtils.toBean(startUser, UserSimpleBaseVO.class));
            taskVO.getProcessInstance().setCreateTime(DateUtils.of(processInstance.getStartTime()));
            // 摘要
            taskVO.getProcessInstance().setSummary(FlowableUtils.getSummary(
                    processDefinitionInfoMap.get(processInstance.getProcessDefinitionId()), processInstance.getProcessVariables()));
        });
    }
}
