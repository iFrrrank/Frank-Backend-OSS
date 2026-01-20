package com.frank.cloud.module.bpm.entity.convert;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessDefinitionRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessInstanceRespVO;
import com.frank.cloud.module.bpm.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.FlowableUtils;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.task.api.Task;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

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
}
