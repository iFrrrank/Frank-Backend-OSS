package com.frank.cloud.module.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 售后操作类型的枚举
 */
@RequiredArgsConstructor
@Getter
public enum AfterSaleOperateTypeEnum {

    /**
     * 会员申请退款
     */
    MEMBER_CREATE(10, "会员申请退款"),

    /**
     * 商家同意退款
     */
    ADMIN_AGREE_APPLY(11, "商家同意退款"),

    /**
     * 商家拒绝退款
     */
    ADMIN_DISAGREE_APPLY(12, "商家拒绝退款"),

    /**
     * 会员填写退货物流信息，快递公司：{deliveryName}，快递单号：{logisticsNo}
     */
    MEMBER_DELIVERY(20, "会员填写退货物流信息，快递公司：{deliveryName}，快递单号：{logisticsNo}"),

    /**
     * 商家收货
     */
    ADMIN_AGREE_RECEIVE(21, "商家收货"),

    /**
     * 商家拒绝收货，原因：{reason}
     */
    ADMIN_DISAGREE_RECEIVE(22, "商家拒绝收货，原因：{reason}"),

    /**
     * 商家发起退款
     */
    ADMIN_REFUND(30, "商家发起退款"),

    /**
     * 退款成功
     */
    SYSTEM_REFUND_SUCCESS(31, "退款成功"),

    /**
     * 退款失败
     */
    SYSTEM_REFUND_FAIL(32, "退款失败"),

    /**
     * 会员取消退款
     */
    MEMBER_CANCEL(40, "会员取消退款");

    /**
     * 售后操作类型值
     */
    private final Integer type;

    /**
     * 售后操作类型名称
     */
    private final String content;
}
