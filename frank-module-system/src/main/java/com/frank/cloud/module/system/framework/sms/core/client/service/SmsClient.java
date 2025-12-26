package com.frank.cloud.module.system.framework.sms.core.client.service;

import com.frank.cloud.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;

import java.util.List;

/**
 * 短信客户端，用于对接各短信平台的 SDK，实现短信发送等功能
 */
public interface SmsClient {

    /**
     * 获取渠道 Id
     *
     * @return 渠道 Id
     */
    Long getId();

    /**
     * 解析短信接收结果
     *
     * @param text 短信接收结果
     * @return 结果内容
     * @throws Throwable 当解析 text 发生异常时，则会抛出异常
     */
    List<SmsReceiveRespDTO> parseSmsReceiveStatus(String text) throws Throwable;

    /**
     * 获取指定的短信模板
     *
     * @param apiTemplateId 短信 API 模板 Id
     * @return 短信模板
     * @throws Throwable 处理失败，抛出异常
     */
    SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) throws Throwable;
}
