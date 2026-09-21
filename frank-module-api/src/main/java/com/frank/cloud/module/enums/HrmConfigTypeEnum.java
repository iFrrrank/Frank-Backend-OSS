package com.frank.cloud.module.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 业务配置类型枚举
 */
@Getter
@AllArgsConstructor
public enum HrmConfigTypeEnum implements ArrayValuable<Integer> {

    /**
     * 招聘淘汰原因
     */
    RECRUIT_ELIMINATE(1, "招聘淘汰原因"),

    /**
     * 新建在职员工字段
     */
    EMPLOYEE_CREATE_ACTIVE_FIELD(2, "新建在职员工字段"),

    /**
     * 新建待入职员工字段
     */
    EMPLOYEE_CREATE_PENDING_FIELD(3, "新建待入职员工字段"),

    /**
     * 员工档案字段
     */
    EMPLOYEE_ARCHIVE_FIELD(4, "员工档案字段");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(HrmConfigTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmConfigTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }
}
