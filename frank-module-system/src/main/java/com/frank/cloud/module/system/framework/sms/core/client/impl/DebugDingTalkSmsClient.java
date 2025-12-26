package com.frank.cloud.module.system.framework.sms.core.client.impl;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;
import com.frank.cloud.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;
import com.frank.cloud.module.system.framework.sms.core.property.SmsChannelProperties;

import java.util.List;

/**
 * 基于钉钉 WebHook 实现的调试的短信客户端实现类
 * 考虑到省钱，我们使用钉钉 WebHook 模拟发送短信，方便调试。
 */
public class DebugDingTalkSmsClient extends AbstractSmsClient {

    public DebugDingTalkSmsClient(SmsChannelProperties properties) {
        super(properties);
        Assert.notEmpty(properties.getApiKey(), "apiKey 不能为空");
        Assert.notEmpty(properties.getApiSecret(), "apiSecret 不能为空");
    }

    @Override
    protected void doInit() {

    }

    /**
     * 解析短信接收结果
     *
     * @param text 短信接收结果
     * @return 结果内容
     * @throws Throwable 当解析 text 发生异常时，则会抛出异常
     */
    @Override
    public List<SmsReceiveRespDTO> parseSmsReceiveStatus(String text) throws Throwable {
        throw new UnsupportedOperationException("模拟短信客户端，暂时无需解析回调");
    }

    /**
     * 获取指定的短信模板
     *
     * @param apiTemplateId 短信 API 模板 Id
     * @return 短信模板
     */
    @Override
    public SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) {
        return new SmsTemplateRespDTO().setId(apiTemplateId).setContent("").setAuditStatus(SmsTemplateAuditStatusEnum.SUCCESS.getStatus()).setAuditReason("");
    }
}
