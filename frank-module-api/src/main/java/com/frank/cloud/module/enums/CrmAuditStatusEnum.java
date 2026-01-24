package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CRM 的审批状态
 */
@RequiredArgsConstructor
@Getter
public enum CrmAuditStatusEnum implements ArrayValuable<Integer> {

    /**
     * 未提交
     */
    DRAFT(0, "未提交"),

    /**
     * 审批中
     */
    PROCESS(10, "审批中"),

    /**
     * 审核通过
     */
    APPROVE(20, "审核通过"),

    /**
     * 审核不通过
     */
    REJECT(30, "审核不通过"),

    /**
     * 已取消
     */
    CANCEL(40, "已取消");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmAuditStatusEnum::getStatus).toArray(Integer[]::new);
    /**
     * 审批状态
     */
    private final Integer status;
    /**
     * 审批名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
