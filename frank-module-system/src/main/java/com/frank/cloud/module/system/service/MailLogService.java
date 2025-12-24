package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.MailAccountDO;
import com.frank.cloud.module.system.entity.MailTemplateDO;

import java.util.Map;

public interface MailLogService {

    /**
     * 创建邮件日志
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param toMail          收件人邮件
     * @param account         邮件账号 Id
     * @param template        邮件模版
     * @param templateContent 邮件模版内容
     * @param templateParams  邮件模版参数
     * @param isSend          是否发送成功
     * @return 邮件日志 Id
     */
    Long createMailLog(Long userId, Integer userType, String toMail, MailAccountDO account, MailTemplateDO template,
                       String templateContent, Map<String, Object> templateParams, Boolean isSend);
}
