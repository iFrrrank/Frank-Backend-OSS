package com.frank.cloud.module.system.framework.mq;

import com.frank.cloud.framework.common.core.KeyValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * Sms 短信相关消息的 Producer
 */
@Slf4j
@Component
public class SystemSmsSendProducer {

    @Resource
    private ApplicationContext applicationContext;

    /**
     * 发送 {@link SystemSmsSendMessage} 消息
     *
     * @param logId          短信日志 Id
     * @param mobile         手机号
     * @param channelId      短信渠道 Id
     * @param apiTemplateId  短信模板 Id
     * @param templateParams 短信模板参数
     */
    public void sendSystemSmsSendMessage(Long logId, String mobile, Long channelId, String apiTemplateId, List<KeyValue<String, Object>> templateParams) {
        SystemSmsSendMessage message = new SystemSmsSendMessage().setLogId(logId).setMobile(mobile);
        message.setChannelId(channelId).setApiTemplateId(apiTemplateId).setTemplateParams(templateParams);
        applicationContext.publishEvent(message);
    }
}
