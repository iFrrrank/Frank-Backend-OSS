package com.frank.cloud.module.system.framework.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Mail 邮件相关消息的 Producer
 */
@Slf4j
@Component
public class MailSendProducer {

    @Resource
    private ApplicationContext applicationContext;

    /**
     * 发送 {@link MailSendMessage} 消息
     *
     * @param sendLogId 发送邮件日志 Id
     * @param mail      接收邮件地址
     * @param accountId 邮件账号 Id
     * @param nickname  邮件发件人
     * @param title     邮件标题
     * @param content   邮件内容
     */
    public void sendMailSendMessage(Long sendLogId, String mail, Long accountId, String nickname, String title, String content) {
        MailSendMessage message = new MailSendMessage().setLogId(sendLogId).setMail(mail).setAccountId(accountId)
                .setNickname(nickname).setTitle(title).setContent(content);
        applicationContext.publishEvent(message);
    }
}
