package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ReUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.MailTemplateDO;
import com.frank.cloud.module.system.entity.vo.MailTemplateSaveReqVO;
import com.frank.cloud.module.system.mapper.MailTemplateMapper;
import com.frank.cloud.module.system.service.MailTemplateService;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.regex.Pattern;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_TEMPLATE_CODE_EXISTS;

@Service
@Validated
@Slf4j
public class MailTemplateServiceImpl implements MailTemplateService {

    @Resource
    private MailTemplateMapper mailTemplateMapper;

    /**
     * 正则表达式，匹配 {} 中的变量
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*?)}");

    /**
     * 创建邮件模版
     *
     * @param createReqVO 创建邮件模版请求
     * @return 邮件模版
     */
    @Override
    public Long createMailTemplate(MailTemplateSaveReqVO createReqVO) {
        // 校验邮件模版编码是否唯一
        validateCodeUnique(null, createReqVO.getCode());

        // 插入
        MailTemplateDO template = BeanUtils.toBean(createReqVO, MailTemplateDO.class).setParams(parseTemplateContentParams(createReqVO.getContent()));
        mailTemplateMapper.insert(template);
        return template.getId();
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
     * 校验邮件模版编码是否唯一
     *
     * @param id   邮件模版 Id
     * @param code 邮件模版编码
     */
    @VisibleForTesting
    void validateCodeUnique(Long id, String code) {
        MailTemplateDO template = mailTemplateMapper.selectByCode(code);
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
}
