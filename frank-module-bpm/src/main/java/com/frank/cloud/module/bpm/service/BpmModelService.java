package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.vo.BpmModelSaveReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmSimpleModelNodeVO;
import com.frank.cloud.module.bpm.entity.vo.BpmSimpleModelUpdateReqVO;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.repository.Model;

import javax.validation.Valid;
import java.util.List;

public interface BpmModelService {

    /**
     * 新建流程模型
     *
     * @param modelVO 新建流程模型请求
     * @return 流程模型 Id
     */
    String createModel(@Valid BpmModelSaveReqVO modelVO);

    /**
     * 修改流程模型
     *
     * @param userId      用户 Id
     * @param updateReqVO 修改流程模型请求
     */
    void updateModel(Long userId, @Valid BpmModelSaveReqVO updateReqVO);

    /**
     * 批量修改模型排序
     *
     * @param userId 用户 Id
     * @param ids    流程模型 Ids
     */
    void updateModelSortBatch(Long userId, List<String> ids);

    /**
     * 将流程模型部署成一个流程定义
     *
     * @param userId 用户 Id
     * @param id     流程模型 Id
     */
    void deployModel(Long userId, String id);

    /**
     * 修改模型状态，实际更新部署的流程定义的状态
     *
     * @param userId 用户 Id
     * @param id     流程模型 Id
     * @param state  流程模型状态
     */
    void updateModelState(Long userId, String id, Integer state);

    /**
     * 修改流程模型的 BPMN XML
     *
     * @param id      流程模型 Id
     * @param bpmnXml BPMN XML
     */
    void updateModelBpmnXml(String id, String bpmnXml);

    /**
     * 删除流程模型
     *
     * @param userId 用户 Id
     * @param id     流程模型 Id
     */
    void deleteModel(Long userId, String id);

    /**
     * 清理流程模型（包括流程实例）
     *
     * @param userId 用户 Id
     * @param id     流程模型 Id
     */
    void cleanModel(Long userId, String id);

    /**
     * 更新仿钉钉流程设计模型
     *
     * @param userId 用户 Id
     * @param reqVO  更新仿钉钉流程设计模型请求
     */
    void updateSimpleModel(Long userId, @Valid BpmSimpleModelUpdateReqVO reqVO);

    /**
     * 通过流程分类编码获取流程模型数量
     *
     * @param category 流程分类编码
     * @return 流程模型数量
     */
    Long getModelCountByCategory(String category);

    /**
     * 获取模型分页列表
     *
     * @param name 模型名称
     * @return 模型分页列表
     */
    List<Model> getModelList(String name);

    /**
     * 获取流程模型
     *
     * @param id 流程模型 Id
     * @return 流程模型
     */
    Model getModel(String id);

    /**
     * 获取流程模型的 BPMN XML
     *
     * @param id 流程模型 Id
     * @return BPMN XML
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    byte[] getModelBpmnXML(String id);

    /**
     * 获取仿钉钉流程设计模型结构
     *
     * @param modelId 流程模型 Id
     * @return 仿钉钉流程设计模型结构
     */
    BpmSimpleModelNodeVO getSimpleModel(String modelId);

    /**
     * 通过流程定义 Id 获取 BPMN Model
     *
     * @param processDefinitionId 流程定义 Id
     * @return BPMN Model
     */
    BpmnModel getBpmnModelByDefinitionId(String processDefinitionId);
}
