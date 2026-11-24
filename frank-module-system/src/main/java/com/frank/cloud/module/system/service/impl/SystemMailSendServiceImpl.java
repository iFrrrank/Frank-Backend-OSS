package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.framework.mq.SystemMailSendProducer;
import com.frank.cloud.module.system.service.SystemMailAccountService;
import com.frank.cloud.module.system.service.SystemMailLogService;
import com.frank.cloud.module.system.service.SystemMailSendService;
import com.frank.cloud.module.system.service.SystemMailTemplateService;
import com.frank.cloud.module.system.service.SystemUserService;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_ACCOUNT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_SEND_MAIL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_SEND_TEMPLATE_PARAM_MISS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_TEMPLATE_NOT_EXISTS;

@Service
@Validated
@Slf4j
public class SystemMailSendServiceImpl implements SystemMailSendService {

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemMailTemplateService mailTemplateService;

    @Resource
    private SystemMailLogService mailLogService;

    @Resource
    private SystemMailSendProducer mailSendProducer;

    @Resource
    private SystemMailAccountService mailAccountService;

    /**
     * 发送单条邮件给管理后台的用户
     *
     * @param mail           邮箱账号
     * @param userId         用户 Id
     * @param templateCode   邮件模版 Id
     * @param templateParams 邮件模版参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleMailToAdmin(String mail, Long userId, String templateCode, Map<String, Object> templateParams) {
        // 如果 mail 为空，则加载用户 Id对应的邮箱
        if (StrUtil.isEmpty(mail)) {
            SystemUserDO user = userService.getUser(userId);
            if (user != null) {
                mail = user.getEmail();
            }
        }
        // 执行发送
        return sendSingleMail(mail, userId, UserTypeEnum.ADMIN.getValue(), templateCode, templateParams);
    }

    /**
     * 发送单条邮件给用户
     *
     * @param mail           邮箱账号
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   邮件模版 Id
     * @param templateParams 邮件模版参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleMail(String mail, Long userId, Integer userType, String templateCode, Map<String, Object> templateParams) {
        // 校验邮箱模版是否合法
        SystemMailTemplateDO template = validateMailTemplate(templateCode);
        // 校验邮箱账号是否合法
        SystemMailAccountDO account = validateMailAccount(template.getAccountId());

        // 校验邮箱是否存在
        mail = validateMail(mail);
        validateTemplateParams(template, templateParams);

        // 创建发送日志。如果模板被禁用，则不发送短信，只记录日志
        Boolean isSend = CommonStatusEnum.ENABLE.getStatus().equals(template.getStatus());
        String title = mailTemplateService.formatMailTemplateContent(template.getTitle(), templateParams);
        String content = mailTemplateService.formatMailTemplateContent(template.getContent(), templateParams);
        Long sendLogId = mailLogService.createMailLog(userId, userType, mail, account, template, content, templateParams, isSend);
        // 发送 MQ 消息，异步执行发送短信
        if (isSend) {
            mailSendProducer.sendSystemMailSendMessage(sendLogId, mail, account.getId(), template.getNickname(), title, content);
        }
        return sendLogId;
    }

    /**
     * 校验邮箱模版是否合法
     *
     * @param templateCode 邮件模板编码
     * @return 邮箱模版
     */
    @VisibleForTesting
    SystemMailTemplateDO validateMailTemplate(String templateCode) {
        // 获取邮件模板。考虑到效率，从缓存中获取
        SystemMailTemplateDO template = mailTemplateService.getMailTemplateByCodeFromCache(templateCode);
        // 邮件模板不存在
        if (template == null) {
            throw exception(MAIL_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验邮箱账号是否合法
     *
     * @param accountId 邮箱账号 Id
     * @return 邮箱账号
     */
    @VisibleForTesting
    SystemMailAccountDO validateMailAccount(Long accountId) {
        // 获取邮箱账号。考虑到效率，从缓存中获取
        SystemMailAccountDO account = mailAccountService.getMailAccountFromCache(accountId);
        // 邮箱账号不存在
        if (account == null) {
            throw exception(MAIL_ACCOUNT_NOT_EXISTS);
        }
        return account;
    }

    /**
     * 校验邮箱账号是否为空
     *
     * @param mail 邮箱账号
     * @return 如果不为空，返回邮箱账号
     */
    @VisibleForTesting
    String validateMail(String mail) {
        if (StrUtil.isEmpty(mail)) {
            throw exception(MAIL_SEND_MAIL_NOT_EXISTS);
        }
        return mail;
    }

    /**
     * 校验邮件参数是否属实
     *
     * @param template       邮箱模板
     * @param templateParams 参数列表
     */
    @VisibleForTesting
    void validateTemplateParams(SystemMailTemplateDO template, Map<String, Object> templateParams) {
        template.getParams().forEach(key -> {
            Object value = templateParams.get(key);
            if (value == null) {
                throw exception(MAIL_SEND_TEMPLATE_PARAM_MISS, key);
            }
        });
    }
}
