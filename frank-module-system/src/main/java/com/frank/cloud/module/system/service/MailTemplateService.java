package com.frank.cloud.module.system.service;

public interface MailTemplateService {

    /**
     * 获取指定邮件账号下的邮件模板数量
     *
     * @param accountId 邮件账号 Id
     * @return 邮件模板数量
     */
    long getMailTemplateCountByAccountId(Long accountId);
}
