package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

/**
 * 仿钉钉的流程设计器的模型节点类型
 */
@Getter
@AllArgsConstructor
public enum BpmSimpleModelNodeTypeEnum implements ArrayValuable<Integer> {

    /**
     * 开始
     */
    START_NODE(0, "开始", "startEvent"),

    /**
     * 结束
     */
    END_NODE(1, "结束", "endEvent"),

    /**
     * 发起人
     * 发起人节点。前端的开始节点，Id 固定
     */
    START_USER_NODE(10, "发起人", "userTask"),

    /**
     * 审批人
     */
    APPROVE_NODE(11, "审批人", "userTask"),

    /**
     * 抄送人
     */
    COPY_NODE(12, "抄送人", "serviceTask"),

    /**
     * 办理人
     */
    TRANSACTOR_NODE(13, "办理人", "userTask"),

    /**
     * 延迟器
     */
    DELAY_TIMER_NODE(14, "延迟器", "receiveTask"),

    /**
     * 触发器
     */
    TRIGGER_NODE(15, "触发器", "serviceTask"),

    /**
     * 子流程
     */
    CHILD_PROCESS(20, "子流程", "callActivity"),

    /**
     * 条件：用于构建流转条件的表达式
     */
    CONDITION_NODE(50, "条件", "sequenceFlow"),

    /**
     * 条件分支
     */
    CONDITION_BRANCH_NODE(51, "条件分支", "exclusiveGateway"),

    /**
     * 并行分支
     * 并行分支使用包容网关实现，条件表达式结果设置为 true
     */
    PARALLEL_BRANCH_NODE(52, "并行分支", "inclusiveGateway"),

    /**
     * 包容分支
     */
    INCLUSIVE_BRANCH_NODE(53, "包容分支", "inclusiveGateway"),

    /**
     * 路由分支
     */
    ROUTER_BRANCH_NODE(54, "路由分支", "exclusiveGateway");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmSimpleModelNodeTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 模型节点类型值
     */
    private final Integer type;

    /**
     * 模型节点类型名
     */
    private final String name;

    /**
     * 模型节点类型
     */
    private final String bpmnType;

    /**
     * 判断是否为分支节点
     *
     * @param type 节点类型
     */
    public static boolean isBranchNode(Integer type) {
        return Objects.equals(CONDITION_BRANCH_NODE.getType(), type) || Objects.equals(PARALLEL_BRANCH_NODE.getType(), type)
                || Objects.equals(INCLUSIVE_BRANCH_NODE.getType(), type) || Objects.equals(ROUTER_BRANCH_NODE.getType(), type);
    }

    public static BpmSimpleModelNodeTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(nodeType -> nodeType.getType().equals(type), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
