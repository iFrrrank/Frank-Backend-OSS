package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.validation.ValidationUtils;
import com.frank.cloud.module.bpm.entity.convert.ModelConvert;
import com.frank.cloud.module.bpm.entity.vo.ModelMetaInfoVO;
import com.frank.cloud.module.bpm.entity.vo.ModelSaveReqVO;
import com.frank.cloud.module.bpm.entity.vo.SimpleModelNodeVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import com.frank.cloud.module.bpm.framework.flowable.core.util.SimpleModelUtils;
import com.frank.cloud.module.bpm.service.ModelService;
import com.frank.cloud.module.bpm.service.ProcessDefinitionService;
import com.frank.cloud.module.enums.BpmModelTypeEnum;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ModelQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MODEL_KEY_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MODEL_KEY_VALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MODEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MODEL_UPDATE_FAIL_NOT_MANAGER;

@Service
public class ModelServiceImpl implements ModelService {

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private ProcessDefinitionService processDefinitionService;

    /**
     * 新建流程模型
     *
     * @param createReqVO 新建流程模型请求
     * @return 流程模型 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createModel(ModelSaveReqVO createReqVO) {
        if (!ValidationUtils.isXmlNCName(createReqVO.getKey())) {
            throw exception(MODEL_KEY_VALID);
        }
        // 1. 校验流程标识已经存在
        Model keyModel = getModelByKey(createReqVO.getKey());
        if (keyModel != null) {
            throw exception(MODEL_KEY_EXISTS, createReqVO.getKey());
        }

        // 2. 创建 Model 对象
        createReqVO.setSort(System.currentTimeMillis()); // 使用当前时间，作为排序
        Model model = repositoryService.newModel();
        ModelConvert.INSTANCE.copyToModel(model, createReqVO);
        // model.setTenantId(FlowableUtils.getTenantId());

        // 3. 保存模型
        saveModel(model, createReqVO);
        return model.getId();
    }

    /**
     * 修改流程模型
     *
     * @param userId      用户 Id
     * @param updateReqVO 修改流程模型请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class) // 因为进行多个操作，所以开启事务
    public void updateModel(Long userId, ModelSaveReqVO updateReqVO) {
        // 1. 校验是否有流程模型的管理权限
        Model model = validateModelManager(updateReqVO.getId(), userId);

        // 2. 填充 Model 信息
        ModelConvert.INSTANCE.copyToModel(model, updateReqVO);

        // 3. 保存模型
        saveModel(model, updateReqVO);
    }

    /**
     * 批量修改模型排序
     *
     * @param userId 用户 Id
     * @param ids    流程模型 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateModelSortBatch(Long userId, List<String> ids) {
        // 1.1 校验流程模型存在
        List<Model> models = repositoryService.createModelQuery().list();
        models.removeIf(model -> !ids.contains(model.getId()));
        if (ids.size() != models.size()) {
            throw exception(MODEL_NOT_EXISTS);
        }
        Map<String, Model> modelMap = convertMap(models, Model::getId);
        // 1.2 校验是否为管理员
        ids.forEach(id -> validateModelManager(id, userId));

        // 保存排序
        long sort = System.currentTimeMillis(); // 使用时间戳 - i 作为排序
        for (int i = ids.size() - 1; i > 0; i--) {
            Model model = modelMap.get(ids.get(i));
            // 更新模型
            ModelMetaInfoVO metaInfo = ModelConvert.INSTANCE.parseMetaInfo(model).setSort(sort);
            model.setMetaInfo(JsonUtils.toJsonString(metaInfo));
            repositoryService.saveModel(model);
            // 更新排序
            processDefinitionService.updateProcessDefinitionSortByModelId(model.getId(), sort);
            sort--;
        }
    }

    /**
     * 修改流程模型的 BPMN XML
     *
     * @param id      流程模型 Id
     * @param bpmnXml BPMN XML
     */
    @Override
    public void updateModelBpmnXml(String id, String bpmnXml) {
        if (StrUtil.isEmpty(bpmnXml)) {
            return;
        }
        repositoryService.addModelEditorSource(id, StrUtil.utf8Bytes(bpmnXml));
    }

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

    /**
     * 通过模型标识获取流程模型
     *
     * @param key 模型标识
     * @return 流程模型
     */
    private Model getModelByKey(String key) {
        return repositoryService.createModelQuery().modelKey(key).singleResult();
    }

    /**
     * 保存模型的基本信息、流程图
     *
     * @param model     流程模型
     * @param saveReqVO 保存流程模型请求
     */
    private void saveModel(Model model, ModelSaveReqVO saveReqVO) {
        // 1. 保存模型的基础信息
        repositoryService.saveModel(model);

        // 2. 保存流程图
        if (ObjUtil.equals(BpmModelTypeEnum.BPMN.getType(), saveReqVO.getType()) && StrUtil.isNotEmpty(saveReqVO.getBpmnXml())) {
            updateModelBpmnXml(model.getId(), saveReqVO.getBpmnXml());
        } else if (ObjUtil.equals(BpmModelTypeEnum.SIMPLE.getType(), saveReqVO.getType()) && saveReqVO.getSimpleModel() != null) {
            // JSON 转换成 bpmnModel
            BpmnModel bpmnModel = SimpleModelUtils.buildBpmnModel(model.getKey(), model.getName(), saveReqVO.getSimpleModel());
            // 保存 Bpmn XML
            updateModelBpmnXml(model.getId(), BpmnModelUtils.getBpmnXml(bpmnModel));
            // 保存 JSON 数据
            updateModelSimpleJson(model.getId(), saveReqVO.getSimpleModel());
        }
    }

    /**
     * 更新流程模型 JSON 数据
     *
     * @param id   流程模型 Id
     * @param node 流程模型节点
     */
    private void updateModelSimpleJson(String id, SimpleModelNodeVO node) {
        if (node == null) {
            return;
        }
        byte[] bytes = JsonUtils.toJsonByte(node);
        repositoryService.addModelEditorSourceExtra(id, bytes);
    }

    /**
     * 校验是否有流程模型的管理权限
     *
     * @param id     流程模型 Id
     * @param userId 用户 Id
     * @return 流程模型
     */
    private Model validateModelManager(String id, Long userId) {
        Model model = validateModelExists(id);
        ModelMetaInfoVO metaInfo = ModelConvert.INSTANCE.parseMetaInfo(model);
        if (metaInfo == null || !CollUtil.contains(metaInfo.getManagerUserIds(), userId)) {
            throw exception(MODEL_UPDATE_FAIL_NOT_MANAGER, model.getName());
        }
        return model;
    }
}
