package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 佣金记录状态枚举
 */
@AllArgsConstructor
@Getter
public enum BrokerageRecordStatusEnum implements ArrayValuable<Integer> {

    /**
     * 待结算
     */
    WAIT_SETTLEMENT(0, "待结算"),

    /**
     * 已结算
     */
    SETTLEMENT(1, "已结算"),

    /**
     * 已取消
     */
    CANCEL(2, "已取消");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BrokerageRecordStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 佣金记录状态值
     */
    private final Integer status;

    /**
     * 佣金记录状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
