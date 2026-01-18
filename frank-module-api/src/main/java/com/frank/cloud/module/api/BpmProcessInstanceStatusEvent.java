package com.frank.cloud.module.api;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.context.ApplicationEvent;

import javax.validation.constraints.NotNull;

/**
 * 流程实例的状态（结果）发生变化的 Event
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpmProcessInstanceStatusEvent extends ApplicationEvent {

    /**
     * 流程实例 Id
     */
    @NotNull(message = "流程实例 Id 不能为空")
    private String id;

    /**
     * 流程实例 key
     */
    @NotNull(message = "流程实例 key 不能为空")
    private String processDefinitionKey;

    /**
     * 流程实例状态
     */
    @NotNull(message = "流程实例状态不能为空")
    private Integer status;

    /**
     * 流程实例结束原因
     */
    private String reason;

    /**
     * 流程实例对应的业务标识，例如说，请假
     */
    private String businessKey;

    public BpmProcessInstanceStatusEvent() {
        // new Object() 保证非空
        super(new Object());
    }

    public BpmProcessInstanceStatusEvent(Object source) {
        super(source);
    }
}
