package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 仿钉钉的流程器设计器条件节点的条件类型
 */
@Getter
@AllArgsConstructor
public enum BpmSimpleModeConditionTypeEnum implements ArrayValuable<Integer> {

    /**
     * 条件表达式
     */
    EXPRESSION(1, "条件表达式"),

    /**
     * 条件规则
     */
    RULE(2, "条件规则");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BpmSimpleModeConditionTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 条件节点类型值
     */
    private final Integer type;

    /**
     * 条件节点类型名
     */
    private final String name;

    public static BpmSimpleModeConditionTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(nodeType -> nodeType.getType().equals(type), values());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
