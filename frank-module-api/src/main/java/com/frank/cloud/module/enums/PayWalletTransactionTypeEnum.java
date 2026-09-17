package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@Getter
@AllArgsConstructor
public enum PayWalletTransactionTypeEnum implements ArrayValuable<Integer> {

    /**
     * 收入
     */
    INCOME(1, "收入"),

    /**
     * 支出
     */
    EXPENSE(2, "支出");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PayWalletTransactionTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 状态值
     */
    private final Integer type;

    /**
     * 状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
