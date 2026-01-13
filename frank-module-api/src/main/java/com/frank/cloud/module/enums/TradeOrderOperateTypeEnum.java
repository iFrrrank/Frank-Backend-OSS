package com.frank.cloud.module.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 订单操作类型的枚举
 */
@RequiredArgsConstructor
@Getter
public enum TradeOrderOperateTypeEnum {

    /**
     * 用户下单
     */
    MEMBER_CREATE(1, "用户下单"),

    /**
     * 订单价格 {oldPayPrice} 修改，调整价格 {adjustPrice}，实际支付金额为 {newPayPrice} 元
     */
    ADMIN_UPDATE_PRICE(2, "订单价格 {oldPayPrice} 修改，调整价格 {adjustPrice}，实际支付金额为 {newPayPrice} 元"),

    /**
     * 用户付款成功
     */
    MEMBER_PAY(10, "用户付款成功"),

    /**
     * 收货地址修改
     */
    ADMIN_UPDATE_ADDRESS(11, "收货地址修改"),

    /**
     * 已发货，快递公司：{expressName}，快递单号：{logisticsNo}
     */
    ADMIN_DELIVERY(20, "已发货，快递公司：{expressName}，快递单号：{logisticsNo}"),

    /**
     * 用户已收货
     */
    MEMBER_RECEIVE(30, "用户已收货"),

    /**
     * 到期未收货，系统自动确认收货
     */
    SYSTEM_RECEIVE(31, "到期未收货，系统自动确认收货"),

    /**
     * 管理员自提收货
     */
    ADMIN_PICK_UP_RECEIVE(32, "管理员自提收货"),

    /**
     * 用户评价
     */
    MEMBER_COMMENT(33, "用户评价"),

    /**
     * 到期未评价，系统自动评价
     */
    SYSTEM_COMMENT(34, "到期未评价，系统自动评价"),

    /**
     * 取消订单
     */
    MEMBER_CANCEL(40, "取消订单"),

    /**
     * 到期未支付，系统自动取消订单
     */
    SYSTEM_CANCEL(41, "到期未支付，系统自动取消订单"),

    // 42 预留：管理员取消订单

    /**
     * 订单全部售后，管理员自动取消订单
     */
    ADMIN_CANCEL_AFTER_SALE(43, "订单全部售后，管理员自动取消订单"),

    /**
     * 删除订单
     */
    MEMBER_DELETE(49, "删除订单");

    /**
     * 订单操作类型值
     */
    private final Integer type;

    /**
     * 订单操作类型名
     */
    private final String content;
}
