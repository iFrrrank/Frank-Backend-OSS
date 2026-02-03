package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * ERP 审核状态枚举
 */
@RequiredArgsConstructor
@Getter
public enum ErpAuditStatusEnum implements ArrayValuable<Integer> {

    /**
     * 待审批
     */
    PROCESS(10, "待审批"),

    /**
     * 已审批
     */
    APPROVE(20, "已审批");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(ErpAuditStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 审核状态
     */
    private final Integer status;

    /**
     * 审核状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
