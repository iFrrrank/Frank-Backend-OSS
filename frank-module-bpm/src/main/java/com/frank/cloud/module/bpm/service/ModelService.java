package com.frank.cloud.module.bpm.service;

public interface ModelService {

    /**
     * 通过流程分类编码获取流程模型数量
     *
     * @param category 流程分类编码
     * @return 流程模型数量
     */
    Long getModelCountByCategory(String category);
}
