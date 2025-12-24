package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.MailTemplateDO;
import com.frank.cloud.module.system.entity.vo.MailTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.MailTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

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
     * 获取邮件模版分页列表
     *
     * @param pageReqVO 邮件模版分页请求
     * @return 邮件模版分页列表
     */
    PageResult<MailTemplateDO> getMailTemplatePage(MailTemplatePageReqVO pageReqVO);

    /**
     * 获取邮件模板列表
     *
     * @return 邮件模板列表
     */
    List<MailTemplateDO> getMailTemplateList();

    /**
     * 获取指定邮件账号下的邮件模板数量
     *
     * @param accountId 邮件账号 Id
     * @return 邮件模板数量
     */
    long getMailTemplateCountByAccountId(Long accountId);

    /**
     * 格式化邮件模版内容
     *
     * @param title          邮件模板标题
     * @param templateParams 邮件模板参数
     * @return 格式化后的邮件模版内容
     */
    String formatMailTemplateContent(String title, Map<String, Object> templateParams);

    /**
     * 从缓存中获取邮件模版
     *
     * @param templateCode 模板模板编码
     * @return 邮件模板
     */
    MailTemplateDO getMailTemplateByCodeFromCache(String templateCode);
}
