package com.frank.cloud.module.bpm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmCategoryDO;
import com.frank.cloud.module.bpm.entity.BpmFormDO;
import com.frank.cloud.module.bpm.entity.BpmProcessDefinitionInfoDO;
import com.frank.cloud.module.bpm.entity.convert.BpmProcessDefinitionConvert;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessDefinitionPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmProcessDefinitionRespVO;
import com.frank.cloud.module.bpm.service.BpmCategoryService;
import com.frank.cloud.module.bpm.service.BpmFormService;
import com.frank.cloud.module.bpm.service.BpmProcessDefinitionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.common.engine.impl.db.SuspensionState;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 流程定义")
@RestController
@RequestMapping("/bpm/process-definition")
@Validated
public class BpmProcessDefinitionController {

    @Resource
    private BpmProcessDefinitionService processDefinitionService;

    @Resource
    private BpmFormService formService;

    @Resource
    private BpmCategoryService categoryService;

    /**
     * 获取流程定义分页列表
     *
     * @param pageReqVO 流程定义分页请求
     * @return 流程定义分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取流程定义分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition:query')")
    public CommonResult<PageResult<BpmProcessDefinitionRespVO>> getProcessDefinitionPage(BpmProcessDefinitionPageReqVO pageReqVO) {
        PageResult<ProcessDefinition> pageResult = processDefinitionService.getProcessDefinitionPage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 获取 Category Map
        Map<String, BpmCategoryDO> categoryMap = categoryService.getCategoryMap(convertSet(pageResult.getList(), ProcessDefinition::getCategory));
        // 获取 Deployment Map
        Map<String, Deployment> deploymentMap = processDefinitionService.getDeploymentMap(convertSet(pageResult.getList(), ProcessDefinition::getDeploymentId));
        // 获取 BpmBpmProcessDefinitionInfoDO Map
        Map<String, BpmProcessDefinitionInfoDO> processDefinitionMap = processDefinitionService.getProcessDefinitionInfoMap(convertSet(pageResult.getList(), ProcessDefinition::getId));
        // 获取 Form Map
        Map<Long, BpmFormDO> formMap = formService.getFormMap(convertSet(processDefinitionMap.values(), BpmProcessDefinitionInfoDO::getFormId));
        return success(BpmProcessDefinitionConvert.INSTANCE.buildProcessDefinitionPage(pageResult, deploymentMap, processDefinitionMap, formMap, categoryMap));
    }

    /**
     * 获取流程定义列表
     *
     * @param suspensionState 中断状态
     * @return 流程定义列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取流程定义列表")
    @Parameter(name = "suspensionState", description = "中断状态，参见 Flowable SuspensionState 枚举", required = true, example = "1")
    public CommonResult<List<BpmProcessDefinitionRespVO>> getProcessDefinitionList(@RequestParam("suspensionState") Integer suspensionState) {
        // 1.1 获取开启的流程定义
        List<ProcessDefinition> list = processDefinitionService.getProcessDefinitionListBySuspensionState(suspensionState);
        if (CollUtil.isEmpty(list)) {
            return success(Collections.emptyList());
        }
        // 1.2 移除不可见的流程定义
        Map<String, BpmProcessDefinitionInfoDO> processDefinitionMap = processDefinitionService.getProcessDefinitionInfoMap(convertSet(list, ProcessDefinition::getId));
        Long userId = getLoginUserId();
        list.removeIf(processDefinition -> {
            BpmProcessDefinitionInfoDO processDefinitionInfo = processDefinitionMap.get(processDefinition.getId());
            // 不存在 | visible 不可见 | 无权限发起
            return processDefinitionInfo == null || Boolean.FALSE.equals(processDefinitionInfo.getVisible()) || !processDefinitionService.canUserStartProcessDefinition(processDefinitionInfo, userId);
        });

        // 2. 拼接 VO 返回
        return success(BpmProcessDefinitionConvert.INSTANCE.buildProcessDefinitionList(list, null, processDefinitionMap, null, null));
    }

    /**
     * 获取流程定义精简列表
     *
     * @return 流程定义精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取流程定义精简列表", description = "只包含未挂起的流程，主要用于前端的下拉选项")
    public CommonResult<List<BpmProcessDefinitionRespVO>> getSimpleProcessDefinitionList() {
        // 只查询未挂起的流程
        List<ProcessDefinition> list = processDefinitionService.getProcessDefinitionListBySuspensionState(SuspensionState.ACTIVE.getStateCode());
        // 拼接 VO 返回，只返回 id、name、key
        return success(convertList(list, definition -> new BpmProcessDefinitionRespVO().setId(definition.getId()).setName(definition.getName()).setKey(definition.getKey())));
    }

    /**
     * 获取流程定义
     *
     * @param id  流程 Id
     * @param key 流程定义标识
     * @return 流程定义
     */
    @GetMapping("/get")
    @Operation(summary = "获取流程定义")
    @Parameter(name = "id", description = "流程 Id", required = true, example = "1024")
    @Parameter(name = "key", description = "流程定义标识", required = true, example = "1024")
    public CommonResult<BpmProcessDefinitionRespVO> getProcessDefinition(@RequestParam(value = "id", required = false) String id, @RequestParam(value = "key", required = false) String key) {
        ProcessDefinition processDefinition = id != null ? processDefinitionService.getProcessDefinition(id) : processDefinitionService.getActiveProcessDefinition(key);
        if (processDefinition == null) {
            return success(null);
        }
        BpmProcessDefinitionInfoDO processDefinitionInfo = processDefinitionService.getProcessDefinitionInfo(processDefinition.getId());
        BpmnModel bpmnModel = processDefinitionService.getProcessDefinitionBpmnModel(processDefinition.getId());
        return success(BpmProcessDefinitionConvert.INSTANCE.buildProcessDefinition(processDefinition, null, processDefinitionInfo, null, null, bpmnModel));
    }
}
