package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmFormDO;
import com.frank.cloud.module.bpm.entity.BpmProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.BpmModelMetaInfoVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessDefinitionPageReqVO;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BpmProcessDefinitionService {

    /**
     * 获取流程定义分页列表
     *
     * @param pageReqVO 流程定义分页请求
     * @return 流程定义分页列表
     */
    PageResult<ProcessDefinition> getProcessDefinitionPage(BpmProcessDefinitionPageReqVO pageReqVO);

    /**
     * 获取 ids 对应的 Deployment Map
     *
     * @param ids 部署 Ids
     * @return 流程部署 Map
     */
    default Map<String, Deployment> getDeploymentMap(Set<String> ids) {
        return convertMap(getDeploymentList(ids), Deployment::getId);
    }

    /**
     * 获取 ids 对应的 Deployment 列表
     *
     * @param ids 部署 Ids
     * @return 流程部署列表
     */
    List<Deployment> getDeploymentList(Set<String> ids);

    /**
     * 获取流程部署
     *
     * @param id 部署 Id
     * @return 流程部署
     */
    Deployment getDeployment(String id);

    default Map<String, BpmProcessDefinitionInfoDO> getProcessDefinitionInfoMap(Set<String> ids) {
        return convertMap(getProcessDefinitionInfoList(ids), BpmProcessDefinitionInfoDO::getProcessDefinitionId);
    }

    /**
     * 获取流程定义列表
     *
     * @param ids 流程定义 Ids
     * @return 流程定义列表
     */
    List<BpmProcessDefinitionInfoDO> getProcessDefinitionInfoList(Collection<String> ids);

    /**
     * 获取流程定义列表
     *
     * @param suspensionState 中断状态
     * @return 流程定义列表
     */
    List<ProcessDefinition> getProcessDefinitionListBySuspensionState(Integer suspensionState);

    /**
     * 校验用户是否可以使用该流程定义，进行流程的发起
     *
     * @param processDefinition 流程定义
     * @param userId            用户 Id
     * @return 是否可以发起流程
     */
    boolean canUserStartProcessDefinition(BpmProcessDefinitionInfoDO processDefinition, Long userId);

    /**
     * 获取流程定义 Id 对应的 ProcessDefinition
     *
     * @param id 流程定义 Id
     * @return 流程定义
     */
    ProcessDefinition getProcessDefinition(String id);

    /**
     * 获取流程定义标识对应激活的流程定义
     *
     * @param key 流程定义标识
     * @return 激活的流程定义
     */
    ProcessDefinition getActiveProcessDefinition(String key);

    /**
     * 获取流程定义信息
     *
     * @param id 流程定义 Id
     * @return 流程定义信息
     */
    BpmProcessDefinitionInfoDO getProcessDefinitionInfo(String id);

    /**
     * 获得流程定义对应的 BPMN
     *
     * @param id 流程定义 Id
     * @return BPMN
     */
    BpmnModel getProcessDefinitionBpmnModel(String id);

    /**
     * 获取 deploymentIds 对应的 ProcessDefinition 列表
     *
     * @param deploymentIds 流程部署 Ids
     * @return 流程定义列表
     */
    List<ProcessDefinition> getProcessDefinitionListByDeploymentIds(Set<String> deploymentIds);

    /**
     * 通过模型 Id 更新 ProcessDefinition 排序
     *
     * @param modelId 流程模型 Id
     * @param sort    排序编号
     */
    void updateProcessDefinitionSortByModelId(String modelId, Long sort);

    /**
     * 基于流程模型，创建流程定义
     *
     * @param model         流程模型
     * @param modelMetaInfo 流程模型元信息
     * @param bpmnBytes     BPMN XML 字节数组
     * @param simpleJson    流程模型 JSON 数据
     * @param form          流程表单
     * @return 流程定义 Id
     */
    String createProcessDefinition(Model model, BpmModelMetaInfoVO modelMetaInfo, byte[] bpmnBytes, String simpleJson, BpmFormDO form);

    /**
     * 获取 deploymentId 对应的 ProcessDefinition
     *
     * @param deploymentId 流程部署 Id
     * @return 流程定义
     */
    ProcessDefinition getProcessDefinitionByDeploymentId(String deploymentId);

    /**
     * 更新流程定义状态
     *
     * @param id    流程定义 Id
     * @param state 流程定义状态
     */
    void updateProcessDefinitionState(String id, Integer state);

    default Map<String, ProcessDefinition> getProcessDefinitionMap(Set<String> ids) {
        return convertMap(getProcessDefinitionList(ids), ProcessDefinition::getId);
    }

    /**
     * 获取流程定义 Ids 对应的 ProcessDefinition 数组
     *
     * @param ids 流程定义 Ids
     * @return 流程定义数组
     */
    List<ProcessDefinition> getProcessDefinitionList(Set<String> ids);
}
