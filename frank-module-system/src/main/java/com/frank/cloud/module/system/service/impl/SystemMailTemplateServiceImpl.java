package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemMailTemplateMapper;
import com.frank.cloud.module.system.service.SystemMailTemplateService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_TEMPLATE_CODE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_TEMPLATE_NOT_EXISTS;

@Service
@Validated
@Slf4j
public class SystemMailTemplateServiceImpl implements SystemMailTemplateService {

    /**
     * 正则表达式，匹配 {} 中的变量
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*?)}");

    @Resource
    private SystemMailTemplateMapper mailTemplateMapper;

    /**
     * 创建邮件模版
     *
     * @param createReqVO 创建邮件模版请求
     * @return 邮件模版
     */
    @Override
    public Long createMailTemplate(SystemMailTemplateSaveReqVO createReqVO) {
        // 校验邮件模版编码是否唯一
        validateCodeUnique(null, createReqVO.getCode());

        // 插入
        SystemMailTemplateDO template = BeanUtils.toBean(createReqVO, SystemMailTemplateDO.class).setParams(parseTemplateContentParams(createReqVO.getContent()));
        mailTemplateMapper.insert(template);
        return template.getId();
    }

    /**
     * 修改邮件模版
     *
     * @param updateReqVO 修改邮件模版请求
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.MAIL_TEMPLATE, allEntries = true)
    // allEntries 清空所有缓存，因为可能修改到 code 字段，不好清理
    public void updateMailTemplate(SystemMailTemplateSaveReqVO updateReqVO) {
        // 校验邮件模版是否存在
        validateMailTemplateExists(updateReqVO.getId());
        // 校验 code 是否唯一
        validateCodeUnique(updateReqVO.getId(), updateReqVO.getCode());

        // 更新
        SystemMailTemplateDO updateObj = BeanUtils.toBean(updateReqVO, SystemMailTemplateDO.class).setParams(parseTemplateContentParams(updateReqVO.getContent()));
        mailTemplateMapper.updateById(updateObj);
    }

    /**
     * 删除邮件模板
     *
     * @param id 邮件模板 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.MAIL_TEMPLATE, allEntries = true)
    public void deleteMailTemplate(Long id) {
        // 校验是否存在
        validateMailTemplateExists(id);
        // 删除
        mailTemplateMapper.deleteById(id);
    }

    /**
     * 获取邮件模版
     *
     * @param id 邮件模版 Id
     * @return 邮件模版
     */
    @Override
    public SystemMailTemplateDO getMailTemplate(Long id) {
        return mailTemplateMapper.selectById(id);
    }

    /**
     * 获取邮件模版分页列表
     *
     * @param pageReqVO 邮件模版分页请求
     * @return 邮件模版分页列表
     */
    @Override
    public PageResult<SystemMailTemplateDO> getMailTemplatePage(SystemMailTemplatePageReqVO pageReqVO) {
        return mailTemplateMapper.selectPage(pageReqVO);
    }

    /**
     * 获取邮件模板列表
     *
     * @return 邮件模板列表
     */
    @Override
    public List<SystemMailTemplateDO> getMailTemplateList() {
        return mailTemplateMapper.selectList();
    }

    /**
     * 获取指定邮件账号下的邮件模板数量
     *
     * @param accountId 邮件账号 Id
     * @return 邮件模板数量
     */
    @Override
    public long getMailTemplateCountByAccountId(Long accountId) {
        return mailTemplateMapper.selectCountByAccountId(accountId);
    }

    /**
     * 格式化邮件模版内容
     *
     * @param title          邮件模板标题
     * @param templateParams 邮件模板参数
     * @return 格式化后的邮件模版内容
     */
    @Override
    public String formatMailTemplateContent(String title, Map<String, Object> templateParams) {
        return StrUtil.format(title, templateParams);
    }

    /**
     * 从缓存中获取邮件模版
     *
     * @param templateCode 模板模板编码
     * @return 邮件模板
     */
    @Override
    @Cacheable(value = RedisKeyConstants.MAIL_TEMPLATE, key = "#code", unless = "#result == null")
    public SystemMailTemplateDO getMailTemplateByCodeFromCache(String templateCode) {
        return mailTemplateMapper.selectByCode(templateCode);
    }

    /**
     * 校验邮件模版编码是否唯一
     *
     * @param id   邮件模版 Id
     * @param code 邮件模版编码
     */
    @VisibleForTesting
    void validateCodeUnique(Long id, String code) {
        SystemMailTemplateDO template = mailTemplateMapper.selectByCode(code);
        if (template == null) {
            return;
        }
        // 存在 template 记录的情况下：新增时，说明重复，更新时，如果 id 不一致，说明也重复
        if (id == null || ObjUtil.notEqual(id, template.getId())) {
            throw exception(MAIL_TEMPLATE_CODE_EXISTS);
        }
    }

    /**
     * 转换邮件模版内容参数
     *
     * @param content 邮件模版内容
     * @return 参数列表
     */
    @VisibleForTesting
    public List<String> parseTemplateContentParams(String content) {
        return ReUtil.findAllGroup1(PATTERN_PARAMS, content);
    }

    /**
     * 校验邮件模版是否存在
     *
     * @param id 邮件模版 Id
     */
    private void validateMailTemplateExists(Long id) {
        if (mailTemplateMapper.selectById(id) == null) {
            throw exception(MAIL_TEMPLATE_NOT_EXISTS);
        }
    }
}
