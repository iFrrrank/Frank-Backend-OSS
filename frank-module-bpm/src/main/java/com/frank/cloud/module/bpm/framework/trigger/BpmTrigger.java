package com.frank.cloud.module.bpm.framework.trigger;

import com.frank.cloud.module.enums.BpmTriggerTypeEnum;

/**
 * BPM 触发器接口
 * 处理不同的动作
 */
public interface BpmTrigger {

    /**
     * 对应触发器类型
     *
     * @return 触发器类型
     */
    BpmTriggerTypeEnum getType();

    /**
     * 触发器执行
     *
     * @param processInstanceId 流程实例 Id
     * @param param             触发器参数
     */
    void execute(String processInstanceId, String param);
}
