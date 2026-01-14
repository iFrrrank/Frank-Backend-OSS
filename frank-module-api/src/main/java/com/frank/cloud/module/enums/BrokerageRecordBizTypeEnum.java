package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 佣金记录业务类型枚举
 */
@AllArgsConstructor
@Getter
public enum BrokerageRecordBizTypeEnum implements ArrayValuable<Integer> {

    /**
     * 获得推广佣金
     */
    ORDER(1, "获得推广佣金", "获得推广佣金 {}", true),

    /**
     * 提现申请
     */
    WITHDRAW(2, "提现申请", "提现申请扣除佣金 {}", false),

    /**
     * 提现申请驳回
     */
    WITHDRAW_REJECT(3, "提现申请驳回", "提现申请驳回，返还佣金 {}", true);

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(BrokerageRecordBizTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 佣金记录业务类型值
     */
    private final Integer type;

    /**
     * 佣金记录业务类型标题
     */
    private final String title;

    /**
     * 佣金记录业务类型描述
     */
    private final String description;

    /**
     * 是否为增加佣金
     */
    private final boolean add;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
