package com.frank.cloud.module.system.framework.sms.core.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 短信渠道编码枚举类
 */
@Getter
@AllArgsConstructor
public enum SystemSmsChannelEnum {

    /**
     * 钉钉
     */
    DEBUG_DING_TALK("DEBUG_DING_TALK", "调试(钉钉)"),

    /**
     * 阿里云
     */
    ALIYUN("ALIYUN", "阿里云"),

    /**
     * 腾讯云
     */
    TENCENT("TENCENT", "腾讯云"),

    /**
     * 华为云
     */
    HUAWEI("HUAWEI", "华为云"),

    /**
     * 七牛云
     */
    QINIU("QINIU", "七牛云");

    /**
     * 短信渠道编码
     */
    private final String code;

    /**
     * 短信渠道名字
     */
    private final String name;

    public static SystemSmsChannelEnum getByCode(String code) {
        return ArrayUtil.firstMatch(o -> o.getCode().equals(code), values());
    }
}
