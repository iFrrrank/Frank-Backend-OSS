package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.module.bpm.service.ModelService;
import org.flowable.engine.RepositoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ModelServiceImpl implements ModelService {

    @Resource
    private RepositoryService repositoryService;

    /**
     * 通过流程分类编码获取流程模型数量
     *
     * @param category 流程分类编码
     * @return 流程模型数量
     */
    @Override
    public Long getModelCountByCategory(String category) {
        return repositoryService.createModelQuery().modelCategory(category).count();
    }
}
