package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.object.PageUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.bpm.entity.BpmFormDO;
import com.frank.cloud.module.bpm.entity.BpmProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.vo.BpmModelMetaInfoVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessDefinitionPageReqVO;
import com.frank.cloud.module.bpm.framework.flowable.core.enums.BpmnModelConstants;
import com.frank.cloud.module.bpm.mapper.BpmProcessDefinitionInfoMapper;
import com.frank.cloud.module.bpm.service.BpmProcessDefinitionService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.common.engine.impl.db.SuspensionState;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.repository.ProcessDefinitionQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.addIfNotNull;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_DEFINITION_KEY_NOT_MATCH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_DEFINITION_NAME_NOT_MATCH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROCESS_DEFINITION_NOT_EXISTS;
import static java.util.Collections.emptyList;

@Slf4j
@Service
public class BpmProcessDefinitionServiceImpl implements BpmProcessDefinitionService {

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private BpmProcessDefinitionInfoMapper processDefinitionMapper;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 获取流程定义分页列表
     *
     * @param pageReqVO 流程定义分页请求
     * @return 流程定义分页列表
     */
    @Override
    public PageResult<ProcessDefinition> getProcessDefinitionPage(BpmProcessDefinitionPageReqVO pageReqVO) {
        ProcessDefinitionQuery query = repositoryService.createProcessDefinitionQuery();
        if (StrUtil.isNotBlank(pageReqVO.getKey())) {
            query.processDefinitionKey(pageReqVO.getKey());
        }
        // 执行查询
        long count = query.count();
        if (count == 0) {
            return PageResult.empty(count);
        }
        List<ProcessDefinition> list = query.orderByProcessDefinitionVersion().desc().listPage(PageUtils.getStart(pageReqVO), pageReqVO.getPageSize());
        return new PageResult<>(list, count);
    }

    /**
     * 获取 ids 对应的 Deployment 列表
     *
     * @param ids 部署 Ids
     * @return 流程部署列表
     */
    @Override
    public List<Deployment> getDeploymentList(Set<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return emptyList();
        }
        List<Deployment> list = new ArrayList<>(ids.size());
        for (String id : ids) {
            addIfNotNull(list, getDeployment(id));
        }
        return list;
    }

    /**
     * 获取流程部署
     *
     * @param id 部署 Id
     * @return 流程部署
     */
    @Override
    public Deployment getDeployment(String id) {
        if (StrUtil.isEmpty(id)) {
            return null;
        }
        return repositoryService.createDeploymentQuery().deploymentId(id).singleResult();
    }

    /**
     * 获取流程定义列表
     *
     * @param ids 流程定义 Ids
     * @return 流程定义列表
     */
    @Override
    public List<BpmProcessDefinitionInfoDO> getProcessDefinitionInfoList(Collection<String> ids) {
        return processDefinitionMapper.selectListByProcessDefinitionIds(ids);
    }

    /**
     * 获取流程定义列表
     *
     * @param suspensionState 中断状态
     * @return 流程定义列表
     */
    @Override
    public List<ProcessDefinition> getProcessDefinitionListBySuspensionState(Integer suspensionState) {
        // 拼接查询条件
        ProcessDefinitionQuery query = repositoryService.createProcessDefinitionQuery();
        if (Objects.equals(SuspensionState.SUSPENDED.getStateCode(), suspensionState)) {
            query.suspended();
        } else if (Objects.equals(SuspensionState.ACTIVE.getStateCode(), suspensionState)) {
            query.active();
        }
        // 执行查询
        // query.processDefinitionTenantId(FlowableUtils.getTenantId());
        return query.list();
    }

    /**
     * 校验用户是否可以使用该流程定义，进行流程的发起
     *
     * @param processDefinition 流程定义
     * @param userId            用户 Id
     * @return 是否可以发起流程
     */
    @Override
    public boolean canUserStartProcessDefinition(BpmProcessDefinitionInfoDO processDefinition, Long userId) {
        if (processDefinition == null) {
            return false;
        }

        // 校验用户是否在允许发起的用户列表中
        if (CollUtil.isNotEmpty(processDefinition.getStartUserIds())) {
            return processDefinition.getStartUserIds().contains(userId);
        }

        // 校验用户是否在允许发起的部门列表中
        if (CollUtil.isNotEmpty(processDefinition.getStartDeptIds())) {
            AdminUserRespDTO user = adminUserApi.getUser(userId).getCheckedData();
            return user != null && user.getDeptId() != null && processDefinition.getStartDeptIds().contains(user.getDeptId());
        }

        // 都为空，则所有人都可以发起
        return true;
    }

    /**
     * 获取流程定义 Id 对应的 ProcessDefinition
     *
     * @param id 流程定义 Id
     * @return 流程定义
     */
    @Override
    public ProcessDefinition getProcessDefinition(String id) {
        return repositoryService.getProcessDefinition(id);
    }

    /**
     * 获取流程定义标识对应激活的流程定义
     *
     * @param key 流程定义标识
     * @return 激活的流程定义
     */
    @Override
    public ProcessDefinition getActiveProcessDefinition(String key) {
        return repositoryService.createProcessDefinitionQuery().processDefinitionKey(key).active().singleResult();
    }

    /**
     * 获取流程定义信息
     *
     * @param id 流程定义 Id
     * @return 流程定义信息
     */
    @Override
    public BpmProcessDefinitionInfoDO getProcessDefinitionInfo(String id) {
        return processDefinitionMapper.selectByProcessDefinitionId(id);
    }

    /**
     * 获得流程定义对应的 BPMN
     *
     * @param id 流程定义 Id
     * @return BPMN
     */
    @Override
    public BpmnModel getProcessDefinitionBpmnModel(String id) {
        return repositoryService.getBpmnModel(id);
    }

    /**
     * 获取 deploymentIds 对应的 ProcessDefinition 列表
     *
     * @param deploymentIds 流程部署 Ids
     * @return 流程定义列表
     */
    @Override
    public List<ProcessDefinition> getProcessDefinitionListByDeploymentIds(Set<String> deploymentIds) {
        if (CollUtil.isEmpty(deploymentIds)) {
            return emptyList();
        }
        return repositoryService.createProcessDefinitionQuery().deploymentIds(deploymentIds).list();
    }

    /**
     * 通过模型 Id 更新 ProcessDefinition 排序
     *
     * @param modelId 流程模型 Id
     * @param sort    排序编号
     */
    @Override
    public void updateProcessDefinitionSortByModelId(String modelId, Long sort) {
        processDefinitionMapper.updateByModelId(modelId, new BpmProcessDefinitionInfoDO().setSort(sort));
    }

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
    @Override
    public String createProcessDefinition(Model model, BpmModelMetaInfoVO modelMetaInfo, byte[] bpmnBytes, String simpleJson, BpmFormDO form) {
        // 创建 Deployment 部署
        Deployment deploy = repositoryService.createDeployment()
                .key(model.getKey()).name(model.getName()).category(model.getCategory())
                .addBytes(model.getKey() + BpmnModelConstants.BPMN_FILE_SUFFIX, bpmnBytes)
                // 禁用 XML Schema 验证，因为有自定义的属性
                .disableSchemaValidation().deploy();

        // 设置 ProcessDefinition 的 category 分类
        ProcessDefinition definition = repositoryService.createProcessDefinitionQuery().deploymentId(deploy.getId()).singleResult();
        repositoryService.setProcessDefinitionCategory(definition.getId(), model.getCategory());
        // 注意 1、ProcessDefinition 的 key 和 name 是通过 BPMN 中的 <bpmn2:process /> 的 id 和 name 决定
        // 注意 2、目前该项目的设计上，需要保证 Model、Deployment、ProcessDefinition 使用相同的 key，保证关联性。否则，会导致 ProcessDefinition 的分页无法查询到。
        if (!Objects.equals(definition.getKey(), model.getKey())) {
            throw exception(PROCESS_DEFINITION_KEY_NOT_MATCH, model.getKey(), definition.getKey());
        }
        if (!Objects.equals(definition.getName(), model.getName())) {
            throw exception(PROCESS_DEFINITION_NAME_NOT_MATCH, model.getName(), definition.getName());
        }

        // 插入拓展表
        BpmProcessDefinitionInfoDO definitionDO = BeanUtils.toBean(modelMetaInfo, BpmProcessDefinitionInfoDO.class)
                .setModelId(model.getId()).setCategory(model.getCategory()).setProcessDefinitionId(definition.getId())
                .setModelType(modelMetaInfo.getType()).setSimpleModel(simpleJson);
        if (form != null) {
            definitionDO.setFormFields(form.getFields()).setFormConf(form.getConf());
        }
        processDefinitionMapper.insert(definitionDO);
        return definition.getId();
    }

    /**
     * 获取 deploymentId 对应的 ProcessDefinition
     *
     * @param deploymentId 流程部署 Id
     * @return 流程定义
     */
    @Override
    public ProcessDefinition getProcessDefinitionByDeploymentId(String deploymentId) {
        if (StrUtil.isEmpty(deploymentId)) {
            return null;
        }
        return repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
    }

    /**
     * 更新流程定义状态
     *
     * @param id    流程定义 Id
     * @param state 流程定义状态
     */
    @Override
    public void updateProcessDefinitionState(String id, Integer state) {
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(id);
        if (processDefinition == null) {
            throw exception(PROCESS_DEFINITION_NOT_EXISTS);
        }

        // 激活
        if (Objects.equals(SuspensionState.ACTIVE.getStateCode(), state)) {
            if (processDefinition.isSuspended()) {
                repositoryService.activateProcessDefinitionById(id, false, null);
            }
            return;
        }
        // 挂起
        if (Objects.equals(SuspensionState.SUSPENDED.getStateCode(), state)) {
            // suspendProcessInstances = false，进行中的任务，不进行挂起。
            // 原因：只要新的流程不允许发起即可，老流程继续可以执行。
            if (!processDefinition.isSuspended()) {
                repositoryService.suspendProcessDefinitionById(id, false, null);
            }
            return;
        }
        log.error("[updateProcessDefinitionState][流程定义({})修改未知状态({})]", id, state);
    }

    /**
     * 获取流程定义 Ids 对应的 ProcessDefinition 数组
     *
     * @param ids 流程定义 Ids
     * @return 流程定义数组
     */
    @Override
    public List<ProcessDefinition> getProcessDefinitionList(Set<String> ids) {
        return repositoryService.createProcessDefinitionQuery().processDefinitionIds(ids).list();
    }
}
