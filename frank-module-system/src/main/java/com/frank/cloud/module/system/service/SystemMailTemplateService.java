package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

public interface SystemMailTemplateService {

    /**
     * 创建邮件模版
     *
     * @param createReqVO 创建邮件模版请求
     * @return 邮件模版
     */
    Long createMailTemplate(@Valid SystemMailTemplateSaveReqVO createReqVO);

    /**
     * 修改邮件模版
     *
     * @param updateReqVO 修改邮件模版请求
     */
    void updateMailTemplate(@Valid SystemMailTemplateSaveReqVO updateReqVO);

    /**
     * 删除邮件模板
     *
     * @param id 邮件模板 Id
     */
    void deleteMailTemplate(Long id);

    /**
     * 批量删除邮件模版
     *
     * @param ids 邮件模板编号列表
     */
    void deleteMailTemplateList(List<Long> ids);

    /**
     * 获取邮件模版
     *
     * @param id 邮件模版 Id
     * @return 邮件模版
     */
    SystemMailTemplateDO getMailTemplate(Long id);

    /**
     * 获取邮件模版分页列表
     *
     * @param pageReqVO 邮件模版分页请求
     * @return 邮件模版分页列表
     */
    PageResult<SystemMailTemplateDO> getMailTemplatePage(SystemMailTemplatePageReqVO pageReqVO);

    /**
     * 获取邮件模板列表
     *
     * @return 邮件模板列表
     */
    List<SystemMailTemplateDO> getMailTemplateList();

    /**
     * 根据状态获取邮件模板列表
     *
     * @param status 状态
     * @return 邮件模板列表
     */
    List<SystemMailTemplateDO> getMailTemplateListByStatus(Integer status);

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
     * @param content        邮件模板内容
     * @param templateParams 邮件模板参数
     * @return 格式化后的邮件模版内容
     */
    String formatMailTemplateContent(String content, Map<String, Object> templateParams);

    /**
     * 从缓存中获取邮件模版
     *
     * @param templateCode 模板模板编码
     * @return 邮件模板
     */
    SystemMailTemplateDO getMailTemplateByCodeFromCache(String templateCode);
}
