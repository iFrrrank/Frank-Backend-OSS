package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.vo.SimpleModelNodeVO;
import org.flowable.engine.repository.Model;

import java.util.List;

public interface ModelService {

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
    SimpleModelNodeVO getSimpleModel(String modelId);
}
