package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.module.bpm.service.ModelService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ModelQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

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

    /**
     * 获取模型分页列表
     *
     * @param name 模型名称
     * @return 模型分页列表
     */
    @Override
    public List<Model> getModelList(String name) {
        ModelQuery modelQuery = repositoryService.createModelQuery();
        if (StrUtil.isNotEmpty(name)) {
            modelQuery.modelNameLike("%" + name + "%");
        }
        // modelQuery.modelTenantId(FlowableUtils.getTenantId());
        return modelQuery.list();
    }
}
