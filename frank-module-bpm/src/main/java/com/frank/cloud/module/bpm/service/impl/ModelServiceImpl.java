package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.bpm.entity.vo.SimpleModelNodeVO;
import com.frank.cloud.module.bpm.service.ModelService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ModelQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MODEL_NOT_EXISTS;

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

    /**
     * 获取流程模型
     *
     * @param id 流程模型 Id
     * @return 流程模型
     */
    @Override
    public Model getModel(String id) {
        return repositoryService.getModel(id);
    }

    /**
     * 获取流程模型的 BPMN XML
     *
     * @param id 流程模型 Id
     * @return BPMN XML
     */
    @Override
    public byte[] getModelBpmnXML(String id) {
        return repositoryService.getModelEditorSource(id);
    }

    /**
     * 获取仿钉钉流程设计模型结构
     *
     * @param modelId 流程模型 Id
     * @return 仿钉钉流程设计模型结构
     */
    @Override
    public SimpleModelNodeVO getSimpleModel(String modelId) {
        Model model = validateModelExists(modelId);
        // 通过 ACT_RE_MODEL 表 EDITOR_SOURCE_EXTRA_VALUE_ID_，获取仿钉钉快搭模型的 JSON 数据
        String json = getModelSimpleJson(model.getId());
        return JsonUtils.parseObject(json, SimpleModelNodeVO.class);
    }

    /**
     * 校验流程模型是否存在
     *
     * @param id 流程模型 Id
     * @return 流程模型
     */
    private Model validateModelExists(String id) {
        Model model = repositoryService.getModel(id);
        if (model == null) {
            throw exception(MODEL_NOT_EXISTS);
        }
        return model;
    }

    /**
     * 获取流程模型的 JSON 数据
     *
     * @param id 流程模型 Id
     * @return 流程模型的 JSON 数据
     */
    private String getModelSimpleJson(String id) {
        byte[] bytes = repositoryService.getModelEditorSourceExtra(id);
        if (ArrayUtil.isEmpty(bytes)) {
            return null;
        }
        return StrUtil.utf8Str(bytes);
    }
}
