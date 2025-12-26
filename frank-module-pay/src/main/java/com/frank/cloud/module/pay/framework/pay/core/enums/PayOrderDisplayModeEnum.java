package com.frank.cloud.module.pay.framework.pay.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付 UI 展示模式
 */
@Getter
@AllArgsConstructor
public enum PayOrderDisplayModeEnum {

    /**
     * Redirect 跳转链接的方式
     */
    URL("url"),

    /**
     * IFrame 内嵌链接的方式【目前暂时用不到】
     */
    IFRAME("iframe"),

    /**
     * HTML 表单提交
     */
    FORM("form"),

    /**
     * 二维码的文字内容
     */
    QR_CODE("qr_code"),

    /**
     * 二维码的图片链接
     */
    QR_CODE_URL("qr_code_url"),

    /**
     * 条形码
     */
    BAR_CODE("bar_code"),

    /**
     * 应用：Android、iOS、微信小程序、微信公众号等，需要做自定义处理的
     */
    APP("app");

    /**
     * 展示模式
     */
    private final String mode;
}
