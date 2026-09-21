package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工合同状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeContractStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未执行
     */
    NOT_PERFORMED(0, "未执行"),

    /**
     * 执行中
     */
    IN_PROGRESS(1, "执行中"),

    /**
     * 已到期
     */
    EXPIRED(2, "已到期");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeContractStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeContractStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
