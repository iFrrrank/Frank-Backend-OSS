package com.frank.cloud.module.bpm.framework.flowable.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * BPM 任务的候选人策略枚举
 * 例如说：分配给指定人审批
 */
@Getter
@AllArgsConstructor
public enum BpmTaskCandidateStrategyEnum implements ArrayValuable<Integer> {

    /**
     * 角色
     */
    ROLE(10, "角色"),

    /**
     * 部门的成员（包括负责人）
     */
    DEPT_MEMBER(20, "部门的成员"),

    /**
     * 部门的负责人
     */
    DEPT_LEADER(21, "部门的负责人"),

    /**
     * 连续多级部门的负责人
     */
    MULTI_DEPT_LEADER_MULTI(23, "连续多级部门的负责人"),

    /**
     * 岗位
     */
    POST(22, "岗位"),

    /**
     * 用户
     */
    USER(30, "用户"),

    /**
     * 审批人自身
     * 当前审批人，可在审批时，选择下一个节点的审批人
     */
    APPROVE_USER_SELECT(34, "审批人自身"),

    /**
     * 发起人自选
     * 申请人自己，可在提交申请时，选择此节点的审批人
     */
    START_USER_SELECT(35, "发起人自选"),

    /**
     * 发起人自己
     * 申请人自己, 一般紧挨开始节点，常用于发起人信息审核场景
     */
    START_USER(36, "发起人自己"),

    /**
     * 发起人部门负责人
     */
    START_USER_DEPT_LEADER(37, "发起人部门负责人"),

    /**
     * 发起人连续多级部门的负责人
     */
    START_USER_DEPT_LEADER_MULTI(38, "发起人连续多级部门的负责人"),

    /**
     * 用户组
     */
    USER_GROUP(40, "用户组"),

    /**
     * 表单内用户字段
     */
    FORM_USER(50, "表单内用户字段"),

    /**
     * 表单内部门负责人
     */
    FORM_DEPT_LEADER(51, "表单内部门负责人"),

    /**
     * 流程表达式
     * 表达式 ExpressionManager
     */
    EXPRESSION(60, "流程表达式"),

    /**
     * 审批人为空
     */
    ASSIGN_EMPTY(1, "审批人为空");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmTaskCandidateStrategyEnum::getStrategy).toArray(Integer[]::new);

    /**
     * BPM 任务的候选人类型
     */
    private final Integer strategy;

    /**
     * BPM 任务的候选人描述
     */
    private final String description;

    public static BpmTaskCandidateStrategyEnum valueOf(Integer strategy) {
        return ArrayUtil.firstMatch(o -> o.getStrategy().equals(strategy), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
