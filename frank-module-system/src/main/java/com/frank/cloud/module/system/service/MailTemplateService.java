package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.MailTemplateDO;
import com.frank.cloud.module.system.entity.vo.MailTemplateSaveReqVO;

import javax.validation.Valid;

public interface MailTemplateService {

    /**
     * 创建邮件模版
     *
     * @param createReqVO 创建邮件模版请求
     * @return 邮件模版
     */
    Long createMailTemplate(@Valid MailTemplateSaveReqVO createReqVO);

    /**
     * 修改邮件模版
     *
     * @param updateReqVO 修改邮件模版请求
     */
    void updateMailTemplate(@Valid MailTemplateSaveReqVO updateReqVO);

    /**
     * 删除邮件模板
     *
     * @param id 邮件模板 Id
     */
    void deleteMailTemplate(Long id);

    /**
     * 获取邮件模版
     *
     * @param id 邮件模版 Id
     * @return 邮件模版
     */
    MailTemplateDO getMailTemplate(Long id);

    /**
     * 获取指定邮件账号下的邮件模板数量
     *
     * @param accountId 邮件账号 Id
     * @return 邮件模板数量
     */
    long getMailTemplateCountByAccountId(Long accountId);
}
