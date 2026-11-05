package com.frank.cloud.module.bpm.framework.trigger.http;

import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.bpm.entity.vo.BpmSimpleModelNodeVO;
import com.frank.cloud.module.bpm.framework.flowable.core.util.BpmHttpRequestUtils;
import com.frank.cloud.module.bpm.service.BpmProcessInstanceService;
import com.frank.cloud.module.enums.BpmHttpRequestParamTypeEnum;
import com.frank.cloud.module.enums.BpmTriggerTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class BpmHttpCallbackTrigger extends BpmAbstractHttpRequestTrigger {

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Override
    public BpmTriggerTypeEnum getType() {
        return BpmTriggerTypeEnum.HTTP_CALLBACK;
    }

    @Override
    public void execute(String processInstanceId, String param) {
        // 1. 解析 http 请求配置
        BpmSimpleModelNodeVO.TriggerSetting.HttpRequestTriggerSetting setting = JsonUtils.parseObject(param,
                BpmSimpleModelNodeVO.TriggerSetting.HttpRequestTriggerSetting.class);
        if (setting == null) {
            log.error("[execute][流程({}) HTTP 回调触发器配置为空]", processInstanceId);
            return;
        }

        // 2. 发起请求
        ProcessInstance processInstance = processInstanceService.getProcessInstance(processInstanceId);
        List<BpmSimpleModelNodeVO.HttpRequestParam> body = setting.getBody() == null
                ? new ArrayList<>() : new ArrayList<>(setting.getBody());
        body.add(new BpmSimpleModelNodeVO.HttpRequestParam()
                .setKey("taskDefineKey") // 重要：回调请求 taskDefineKey 需要传给被调用方，用于回调执行
                .setType(BpmHttpRequestParamTypeEnum.FIXED_VALUE.getType()).setValue(setting.getCallbackTaskDefineKey()));
        BpmHttpRequestUtils.executeBpmHttpRequest(processInstance,
                setting.getUrl(), setting.getHeader(), body, false, null);
    }
}

