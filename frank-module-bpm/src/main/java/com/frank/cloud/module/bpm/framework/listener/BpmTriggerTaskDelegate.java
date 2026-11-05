package com.frank.cloud.module.bpm.framework.listener;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmnModelUtils;
import com.frank.cloud.module.bpm.framework.trigger.BpmTrigger;
import com.frank.cloud.module.enums.BpmTriggerTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.FlowElement;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.EnumMap;
import java.util.List;

/**
 * 处理触发器任务 {@link JavaDelegate} 的实现类
 * 目前只有 Simple 设计器【触发器节点】使用
 */
@Component(BpmTriggerTaskDelegate.BEAN_NAME)
@Slf4j
public class BpmTriggerTaskDelegate implements JavaDelegate {

    public static final String BEAN_NAME = "bpmTriggerTaskDelegate";
    private final EnumMap<BpmTriggerTypeEnum, BpmTrigger> triggerMap = new EnumMap<>(BpmTriggerTypeEnum.class);

    @Autowired(required = false)
    private List<BpmTrigger> triggers;

    @PostConstruct
    private void init() {
        if (CollUtil.isNotEmpty(triggers)) {
            triggers.forEach(trigger -> triggerMap.put(trigger.getType(), trigger));
        }
    }

    @Override
    public void execute(DelegateExecution execution) {
        FlowElement flowElement = execution.getCurrentFlowElement();
        BpmTriggerTypeEnum bpmTriggerType = BpmnModelUtils.parserTriggerType(flowElement);
        BpmTrigger bpmTrigger = triggerMap.get(bpmTriggerType);
        if (bpmTrigger == null) {
            log.error("[execute][FlowElement({}), {}找不到匹配的触发器]", execution.getCurrentActivityId(), flowElement);
            return;
        }
        bpmTrigger.execute(execution.getProcessInstanceId(), BpmnModelUtils.parserTriggerParam(flowElement));
    }
}
