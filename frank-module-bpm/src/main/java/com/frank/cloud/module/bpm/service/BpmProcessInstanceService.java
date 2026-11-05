package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.BpmProcessInstanceCreateReqDTO;
import com.frank.cloud.module.bpm.entity.vo.BpmApprovalDetailReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmApprovalDetailRespVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstanceBpmnModelViewRespVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstanceCancelReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstanceCreateReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessInstancePageReqVO;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.runtime.ProcessInstance;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BpmProcessInstanceService {

    /**
     * 创建流程实例
     *
     * @param userId      用户 Id
     * @param createReqVO 创建流程实例请求
     * @return 流程实例 Id
     */
    String createProcessInstance(Long userId, @Valid BpmProcessInstanceCreateReqVO createReqVO);

    /**
     * 创建流程实例（提供给内部）
     *
     * @param userId       用户 Id
     * @param createReqDTO 创建流程实例请求
     * @return 流程实例 Id
     */
    String createProcessInstance(Long userId, @Valid BpmProcessInstanceCreateReqDTO createReqDTO);

    /**
     * 获取流程实例
     *
     * @param id 流程实例 Id
     * @return 流程实例
     */
    ProcessInstance getProcessInstance(String id);

    /**
     * 用户取消流程实例
     *
     * @param userId      用户 Id
     * @param cancelReqVO 取消流程实例请求
     */
    void cancelProcessInstanceByStartUser(Long userId, @Valid BpmProcessInstanceCancelReqVO cancelReqVO);

    /**
     * 管理员取消流程实例
     *
     * @param userId      用户 Id
     * @param cancelReqVO 管理员取消流程实例请求
     */
    void cancelProcessInstanceByAdmin(Long userId, BpmProcessInstanceCancelReqVO cancelReqVO);

    /**
     * 获取下一个执行的流程节点
     *
     * @param userId 用户 Id
     * @param reqVO  审批请求
     * @return 流程节点列表
     */
    List<BpmApprovalDetailRespVO.ActivityNode> getNextApprovalNodes(Long userId, @Valid BpmApprovalDetailReqVO reqVO);

    /**
     * 获取流程实例的 BPMN 模型视图
     *
     * @param id 流程实例 Id
     * @return BPMN 模型视图
     */
    BpmProcessInstanceBpmnModelViewRespVO getProcessInstanceBpmnModelView(String id);

    /**
     * 更新 ProcessInstance 变量
     *
     * @param id        流程 Id
     * @param variables 流程变量
     */
    void updateProcessInstanceVariables(String id, Map<String, Object> variables);

    /**
     * 移除流程实例变量
     *
     * @param id            流程实例 Id
     * @param variableNames 流程变量名称集合
     */
    void removeProcessInstanceVariables(String id, Collection<String> variableNames);

    /**
     * 获取流程实例分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 流程实例分页请求
     * @return 流程实例分页列表
     */
    PageResult<HistoricProcessInstance> getProcessInstancePage(Long userId, @Valid BpmProcessInstancePageReqVO pageReqVO);

    /**
     * 获取流程审批详情
     * 可以是准备发起的流程、进行中的流程、已经结束的流程
     *
     * @param loginUserId 登录用户 Id
     * @param reqVO       流程审批请求
     * @return 流程实例进度
     */
    BpmApprovalDetailRespVO getApprovalDetail(Long loginUserId, @Valid BpmApprovalDetailReqVO reqVO);

    /**
     * 获取历史流程实例
     *
     * @param id 流程实例 Id
     * @return 历史流程实例
     */
    HistoricProcessInstance getHistoricProcessInstance(String id);

    /**
     * 更新流程实例状态为不通过
     *
     * @param processInstance 流程实例
     * @param reason          流程实例不通过的理由
     */
    void updateProcessInstanceReject(ProcessInstance processInstance, String reason);

    /**
     * 获取历史流程实例 Map
     *
     * @param ids 流程实例 Id 集合
     * @return 历史流程实例 Map
     */
    default Map<String, HistoricProcessInstance> getHistoricProcessInstanceMap(Set<String> ids) {
        return convertMap(getHistoricProcessInstances(ids), HistoricProcessInstance::getId);
    }

    /**
     * 获取历史流程实例列表
     *
     * @param ids 流程实例 Id 集合
     * @return 历史流程实例列表
     */
    List<HistoricProcessInstance> getHistoricProcessInstances(Set<String> ids);

    /**
     * 获取流程实例列表 Map
     *
     * @param ids 流程实例 Id 集合
     * @return 流程实例列表 Map
     */
    default Map<String, ProcessInstance> getProcessInstanceMap(Set<String> ids) {
        return convertMap(getProcessInstances(ids), ProcessInstance::getProcessInstanceId);
    }

    /**
     * 获取流程实例列表
     *
     * @param ids 流程实例 Id 集合
     * @return 流程实例列表
     */
    List<ProcessInstance> getProcessInstances(Set<String> ids);
}
