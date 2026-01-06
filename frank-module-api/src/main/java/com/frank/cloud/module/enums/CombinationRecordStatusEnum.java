package com.frank.cloud.module.enums;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 拼团状态枚举
 */
@AllArgsConstructor
@Getter
public enum CombinationRecordStatusEnum implements ArrayValuable<Integer> {

    /**
     * 进行中
     */
    IN_PROGRESS(0, "进行中"),

    /**
     * 拼团成功
     */
    SUCCESS(1, "拼团成功"),

    /**
     * 拼团失败
     */
    FAILED(2, "拼团失败");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CombinationRecordStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态值
     */
    private final Integer status;

    /**
     * 状态名
     */
    private final String name;

    public static boolean isSuccess(Integer status) {
        return ObjectUtil.equal(status, SUCCESS.getStatus());
    }

    public static boolean isInProgress(Integer status) {
        return ObjectUtil.equal(status, IN_PROGRESS.getStatus());
    }

    public static boolean isFailed(Integer status) {
        return ObjectUtil.equal(status, FAILED.getStatus());
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
