package com.frank.cloud.module.enums;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * CRM 商品状态
 */
@Getter
@AllArgsConstructor
public enum CrmProductStatusEnum implements ArrayValuable<Integer> {

    /**
     * 下架
     */
    DISABLE(0, "下架"),

    /**
     * 上架
     */
    ENABLE(1, "上架");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmProductStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;

    /**
     * 状态名
     */
    private final String name;

    public static boolean isEnable(Integer status) {
        return ObjUtil.equal(ENABLE.status, status);
    }

    public static boolean isDisable(Integer status) {
        return ObjUtil.equal(DISABLE.status, status);
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
