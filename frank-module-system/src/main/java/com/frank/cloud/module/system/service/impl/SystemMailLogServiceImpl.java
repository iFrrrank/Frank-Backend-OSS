package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.MailSendStatusEnum;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.SystemMailLogDO;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailLogPageReqVO;
import com.frank.cloud.module.system.mapper.SystemMailLogMapper;
import com.frank.cloud.module.system.service.SystemMailLogService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Objects;

@Service
@Validated
public class SystemMailLogServiceImpl implements SystemMailLogService {

    @Resource
    private SystemMailLogMapper mailLogMapper;

    /**
     * 获取邮箱日志分页列表
     *
     * @param pageVO 分页请求
     * @return 邮箱日志分页列表
     */
    @Override
    public PageResult<SystemMailLogDO> getMailLogPage(SystemMailLogPageReqVO pageVO) {
        return mailLogMapper.selectPage(pageVO);
    }

    /**
     * 获取邮箱日志
     *
     * @param id 邮箱日志 Id
     * @return 邮箱日志
     */
    @Override
    public SystemMailLogDO getMailLog(Long id) {
        return mailLogMapper.selectById(id);
    }

    /**
     * 创建邮件日志
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param toMail          收件人邮件
     * @param account         邮件账号信息
     * @param template        邮件模版
     * @param templateContent 邮件模版内容
     * @param templateParams  邮件模版参数
     * @param isSend          是否发送成功
     * @return 邮件日志 Id
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    @Override
    public Long createMailLog(Long userId, Integer userType, String toMail, SystemMailAccountDO account, SystemMailTemplateDO template,
                              String templateContent, Map<String, Object> templateParams, Boolean isSend) {
        SystemMailLogDO.SystemMailLogDOBuilder logDOBuilder = SystemMailLogDO.builder();
        // 根据是否要发送，设置状态
        logDOBuilder.sendStatus(Objects.equals(isSend, true) ? MailSendStatusEnum.INIT.getStatus() : MailSendStatusEnum.IGNORE.getStatus())
                // 用户信息
                .userId(userId).userType(userType).toMail(toMail)
                .accountId(account.getId()).fromMail(account.getMail())
                // 模板相关字段
                .templateId(template.getId()).templateCode(template.getCode()).templateNickname(template.getNickname())
                .templateTitle(template.getTitle()).templateContent(templateContent).templateParams(templateParams);

        // 插入数据库
        SystemMailLogDO mailLogDO = logDOBuilder.build();
        mailLogMapper.insert(mailLogDO);
        return mailLogDO.getId();
    }
}
