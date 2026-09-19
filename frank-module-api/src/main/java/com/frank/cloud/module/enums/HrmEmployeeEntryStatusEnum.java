package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import com.frank.cloud.framework.common.util.collection.SetUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Set;

/**
 * HRM 员工入职状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeEntryStatusEnum implements ArrayValuable<Integer> {

    /**
     * 在职
     */
    ACTIVE(1, "在职"),

    /**
     * 待入职
     */
    PENDING_ENTRY(2, "待入职"),

    /**
     * 待离职
     */
    PENDING_LEAVE(3, "待离职"),

    /**
     * 离职
     */
    LEFT(4, "离职");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmEmployeeEntryStatusEnum::getStatus).toArray(Integer[]::new);

    public static final Set<Integer> ACTIVE_STATUSES = SetUtils.asSet(ACTIVE.getStatus(), PENDING_LEAVE.getStatus());

    /**
     * 状态值
     */
    private final Integer status;

    /**
     * 状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeEntryStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }
}
