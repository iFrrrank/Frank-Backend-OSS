package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@Getter
@AllArgsConstructor
public enum SpuStatusEnum implements ArrayValuable<Integer> {

    /**
     * 回收站
     */
    RECYCLE(-1, "回收站"),

    /**
     * 下架
     */
    DISABLE(0, "下架"),

    /**
     * 上架
     */
    ENABLE(1, "上架");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(SpuStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 状态名
     */
    private final String name;

    /**
     * 判断是否处于【上架】状态
     *
     * @param status 状态
     * @return 是否处于【上架】状态
     */
    public static boolean isEnable(Integer status) {
        return ENABLE.getStatus().equals(status);
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
