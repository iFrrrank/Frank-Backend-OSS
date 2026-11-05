package com.frank.cloud.module.bpm.framework.trigger.form;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.bpm.entity.vo.BpmSimpleModelNodeVO.TriggerSetting.FormTriggerSetting;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import com.frank.cloud.module.bpm.framework.flowable.core.util.SimpleModelUtils;
import com.frank.cloud.module.bpm.framework.trigger.BpmTrigger;
import com.frank.cloud.module.bpm.service.BpmProcessInstanceService;
import com.frank.cloud.module.enums.BpmTriggerTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class BpmFormUpdateTrigger implements BpmTrigger {

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Override
    public BpmTriggerTypeEnum getType() {
        return BpmTriggerTypeEnum.FORM_UPDATE;
    }

    @Override
    public void execute(String processInstanceId, String param) {
        // 1. 解析更新流程表单配置
        List<FormTriggerSetting> settings = JsonUtils.parseObject(param, new TypeReference<List<FormTriggerSetting>>() {});
        if (CollUtil.isEmpty(settings)) {
            log.error("[execute][流程({}) 更新流程表单触发器配置为空]", processInstanceId);
            return;
        }

        // 2. 获取流程变量
        Map<String, Object> processVariables = processInstanceService.getProcessInstance(processInstanceId).getProcessVariables();

        // 3. 更新流程变量
        for (FormTriggerSetting setting : settings) {
            if (CollUtil.isEmpty(setting.getUpdateFormFields())) {
                continue;
            }
            // 配置了条件，判断条件是否满足
            boolean isFormUpdateNeeded = true;
            if (setting.getConditionType() != null) {
                String conditionExpression = SimpleModelUtils.buildConditionExpression(
                        setting.getConditionType(), setting.getConditionExpression(), setting.getConditionGroups());
                isFormUpdateNeeded = BpmnModelUtils.evalConditionExpress(processVariables, conditionExpression);
            }
            // 更新流程表单
            if (isFormUpdateNeeded) {
                processInstanceService.updateProcessInstanceVariables(processInstanceId, setting.getUpdateFormFields());
            }
        }
    }
}

