package com.frank.cloud.module.bpm.entity.convert;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.vo.DeptSimpleBaseVO;
import com.frank.cloud.module.bpm.entity.vo.ModelMetaInfoVO;
import com.frank.cloud.module.bpm.entity.vo.ModelRespVO;
import com.frank.cloud.module.bpm.entity.vo.ModelSaveReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessDefinitionRespVO;
import com.frank.cloud.module.bpm.entity.vo.SimpleModelNodeVO;
import com.frank.cloud.module.bpm.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import org.flowable.common.engine.impl.db.SuspensionState;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Mapper
public interface ModelConvert {

    ModelConvert INSTANCE = Mappers.getMapper(ModelConvert.class);

    default List<ModelRespVO> buildModelList(List<Model> list, Map<Long, FormDO> formMap, Map<String, CategoryDO> categoryMap,
                                             Map<String, Deployment> deploymentMap, Map<String, ProcessDefinition> processDefinitionMap,
                                             Map<Long, AdminUserRespDTO> userMap, Map<Long, DeptRespDTO> deptMap) {
        List<ModelRespVO> result = convertList(list, model -> {
            ModelMetaInfoVO metaInfo = parseMetaInfo(model);
            FormDO form = metaInfo != null ? formMap.get(metaInfo.getFormId()) : null;
            CategoryDO category = categoryMap.get(model.getCategory());
            Deployment deployment = model.getDeploymentId() != null ? deploymentMap.get(model.getDeploymentId()) : null;
            ProcessDefinition processDefinition = model.getDeploymentId() != null ? processDefinitionMap.get(model.getDeploymentId()) : null;
            List<AdminUserRespDTO> startUsers = metaInfo != null ? convertList(metaInfo.getStartUserIds(), userMap::get) : null;
            List<DeptRespDTO> startDepts = metaInfo != null ? convertList(metaInfo.getStartDeptIds(), deptMap::get) : null;
            return buildModel0(model, metaInfo, form, category, deployment, processDefinition, startUsers, startDepts);
        });
        // 排序
        result.sort(Comparator.comparing(ModelMetaInfoVO::getSort));
        return result;
    }

    default ModelMetaInfoVO parseMetaInfo(Model model) {
        ModelMetaInfoVO vo = JsonUtils.parseObject(model.getMetaInfo(), ModelMetaInfoVO.class);
        if (vo == null) {
            return null;
        }
        if (vo.getManagerUserIds() == null) {
            vo.setManagerUserIds(Collections.emptyList());
        }
        if (vo.getStartUserIds() == null) {
            vo.setStartUserIds(Collections.emptyList());
        }
        // 如果为空，兜底处理，使用 createTime 创建时间
        if (vo.getSort() == null) {
            vo.setSort(model.getCreateTime().getTime());
        }
        return vo;
    }

    default ModelRespVO buildModel0(Model model, ModelMetaInfoVO metaInfo, FormDO form, CategoryDO category,
                                    Deployment deployment, ProcessDefinition processDefinition, List<AdminUserRespDTO> startUsers, List<DeptRespDTO> startDepts) {
        ModelRespVO modelRespVO = new ModelRespVO().setId(model.getId()).setName(model.getName())
                .setKey(model.getKey()).setCategory(model.getCategory()).setCreateTime(DateUtils.of(model.getCreateTime()));
        // Form
        BeanUtils.copyProperties(metaInfo, modelRespVO);
        if (form != null) {
            modelRespVO.setFormName(form.getName());
        }
        // Category
        if (category != null) {
            modelRespVO.setCategoryName(category.getName());
        }
        // ProcessDefinition
        if (processDefinition != null) {
            modelRespVO.setProcessDefinition(com.frank.cloud.framework.common.util.object.BeanUtils.toBean(processDefinition, ProcessDefinitionRespVO.class));
            modelRespVO.getProcessDefinition().setSuspensionState(processDefinition.isSuspended() ? SuspensionState.SUSPENDED.getStateCode() : SuspensionState.ACTIVE.getStateCode());
            if (deployment != null) {
                modelRespVO.getProcessDefinition().setDeploymentTime(DateUtils.of(deployment.getDeploymentTime()));
            }
        }
        // User、Dept
        modelRespVO.setStartUsers(com.frank.cloud.framework.common.util.object.BeanUtils.toBean(startUsers, UserSimpleBaseVO.class))
                .setStartDepts(com.frank.cloud.framework.common.util.object.BeanUtils.toBean(startDepts, DeptSimpleBaseVO.class));
        return modelRespVO;
    }

    default ModelRespVO buildModel(Model model, byte[] bpmnBytes, SimpleModelNodeVO simpleModel) {
        ModelMetaInfoVO metaInfo = parseMetaInfo(model);
        ModelRespVO modelVO = buildModel0(model, metaInfo, null, null, null, null, null, null);
        if (ArrayUtil.isNotEmpty(bpmnBytes)) {
            modelVO.setBpmnXml(BpmnModelUtils.getBpmnXml(bpmnBytes));
        }
        modelVO.setSimpleModel(simpleModel);
        return modelVO;
    }

    default void copyToModel(Model model, ModelSaveReqVO reqVO) {
        model.setName(reqVO.getName());
        model.setKey(reqVO.getKey());
        model.setCategory(reqVO.getCategory());
        model.setMetaInfo(JsonUtils.toJsonString(com.frank.cloud.framework.common.util.object.BeanUtils.toBean(reqVO, ModelMetaInfoVO.class)));
    }
}
