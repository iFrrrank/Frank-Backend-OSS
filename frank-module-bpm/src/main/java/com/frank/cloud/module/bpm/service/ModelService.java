package com.frank.cloud.module.bpm.service;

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
}
