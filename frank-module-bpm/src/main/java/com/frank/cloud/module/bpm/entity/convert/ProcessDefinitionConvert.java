package com.frank.cloud.module.bpm.entity.convert;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.ProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessDefinitionRespVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.common.engine.impl.db.SuspensionState;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Mapper
public interface ProcessDefinitionConvert {

    ProcessDefinitionConvert INSTANCE = Mappers.getMapper(ProcessDefinitionConvert.class);

    default PageResult<ProcessDefinitionRespVO> buildProcessDefinitionPage(PageResult<ProcessDefinition> page, Map<String, Deployment> deploymentMap,
                                                                           Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap, Map<Long, FormDO> formMap,
                                                                           Map<String, CategoryDO> categoryMap) {
        List<ProcessDefinitionRespVO> list = buildProcessDefinitionList(page.getList(), deploymentMap, processDefinitionInfoMap, formMap, categoryMap);
        return new PageResult<>(list, page.getTotal());
    }

    default List<ProcessDefinitionRespVO> buildProcessDefinitionList(List<ProcessDefinition> list, Map<String, Deployment> deploymentMap,
                                                                     Map<String, ProcessDefinitionInfoDO> processDefinitionInfoMap, Map<Long, FormDO> formMap,
                                                                     Map<String, CategoryDO> categoryMap) {
        List<ProcessDefinitionRespVO> result = CollectionUtils.convertList(list, definition -> {
            Deployment deployment = MapUtil.get(deploymentMap, definition.getDeploymentId(), Deployment.class);
            ProcessDefinitionInfoDO processDefinitionInfo = MapUtil.get(processDefinitionInfoMap, definition.getId(), ProcessDefinitionInfoDO.class);
            FormDO form = null;
            if (processDefinitionInfo != null) {
                form = MapUtil.get(formMap, processDefinitionInfo.getFormId(), FormDO.class);
            }
            CategoryDO category = MapUtil.get(categoryMap, definition.getCategory(), CategoryDO.class);
            return buildProcessDefinition(definition, deployment, processDefinitionInfo, form, category, null);
        });
        // 排序
        result.sort(Comparator.comparing(ProcessDefinitionRespVO::getSort));
        return result;
    }

    default ProcessDefinitionRespVO buildProcessDefinition(ProcessDefinition definition, Deployment deployment, ProcessDefinitionInfoDO processDefinitionInfo,
                                                           FormDO form, CategoryDO category, BpmnModel bpmnModel) {
        ProcessDefinitionRespVO respVO = BeanUtils.toBean(definition, ProcessDefinitionRespVO.class);
        respVO.setSuspensionState(definition.isSuspended() ? SuspensionState.SUSPENDED.getStateCode() : SuspensionState.ACTIVE.getStateCode());
        if (deployment != null) {
            respVO.setDeploymentTime(LocalDateTimeUtil.of(deployment.getDeploymentTime()));
        }
        if (processDefinitionInfo != null) {
            copyTo(processDefinitionInfo, respVO);
            if (form != null) {
                respVO.setFormName(form.getName());
            }
        }
        if (category != null) {
            respVO.setCategoryName(category.getName());
        }
        if (bpmnModel != null) {
            respVO.setBpmnXml(BpmnModelUtils.getBpmnXml(bpmnModel));
        }
        return respVO;
    }

    @Mapping(source = "from.id", target = "to.id", ignore = true)
    void copyTo(ProcessDefinitionInfoDO from, @MappingTarget ProcessDefinitionRespVO to);
}
