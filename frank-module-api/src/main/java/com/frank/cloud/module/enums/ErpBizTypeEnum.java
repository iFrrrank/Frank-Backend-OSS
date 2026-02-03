package com.frank.cloud.module.enums;

import com.frank.cloud.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * ERP 业务类型枚举
 */
@RequiredArgsConstructor
@Getter
public enum ErpBizTypeEnum implements ArrayValuable<Integer> {

    /**
     * 采购订单
     */
    PURCHASE_ORDER(10, "采购订单"),

    /**
     * 采购入库
     */
    PURCHASE_IN(11, "采购入库"),

    /**
     * 采购退货
     */
    PURCHASE_RETURN(12, "采购退货"),

    /**
     * 销售订单
     */
    SALE_ORDER(20, "销售订单"),

    /**
     * 销售出库
     */
    SALE_OUT(21, "销售出库"),

    /**
     * 销售退货
     */
    SALE_RETURN(22, "销售退货");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(ErpBizTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 业务类型
     */
    private final Integer type;

    /**
     * 业务类型名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
