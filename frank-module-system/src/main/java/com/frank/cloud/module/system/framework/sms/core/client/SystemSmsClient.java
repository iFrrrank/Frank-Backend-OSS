package com.frank.cloud.module.system.framework.sms.core.client;

import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SystemSmsReceiveRespDTO;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SystemSmsSendRespDTO;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SystemSmsTemplateRespDTO;

import java.util.List;

/**
 * 短信客户端，用于对接各短信平台的 SDK，实现短信发送等功能
 */
public interface SystemSmsClient {

    /**
     * 获取渠道 Id
     *
     * @return 渠道 Id
     */
    Long getId();

    /**
     * 发送消息
     *
     * @param logId          日志 Id
     * @param mobile         手机号
     * @param apiTemplateId  短信 API 的模板 Id
     * @param templateParams 短信模板参数。通过 List 数组，保证参数的顺序
     * @return 短信发送结果
     */
    SystemSmsSendRespDTO sendSms(Long logId, String mobile, String apiTemplateId, List<KeyValue<String, Object>> templateParams) throws Throwable;

    /**
     * 解析短信接收结果
     *
     * @param text 短信接收结果
     * @return 结果内容
     * @throws Throwable 当解析 text 发生异常时，则会抛出异常
     */
    List<SystemSmsReceiveRespDTO> parseSmsReceiveStatus(String text) throws Throwable;

    /**
     * 获取指定的短信模板
     *
     * @param apiTemplateId 短信 API 模板 Id
     * @return 短信模板
     * @throws Throwable 处理失败，抛出异常
     */
    SystemSmsTemplateRespDTO getSmsTemplate(String apiTemplateId) throws Throwable;
}
