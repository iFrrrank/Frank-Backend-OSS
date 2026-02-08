package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.service.SystemNotifyMessageService;
import com.frank.cloud.module.system.service.SystemNotifySendService;
import com.frank.cloud.module.system.service.SystemNotifyTemplateService;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTICE_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTIFY_SEND_TEMPLATE_PARAM_MISS;

@Service
@Validated
@Slf4j
public class SystemNotifySendServiceImpl implements SystemNotifySendService {

    @Resource
    private SystemNotifyTemplateService notifyTemplateService;

    @Resource
    private SystemNotifyMessageService notifyMessageService;

    /**
     * 发送单条站内信给用户
     *
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleNotify(Long userId, Integer userType, String templateCode, Map<String, Object> templateParams) {
        // 校验站内信模板
        SystemNotifyTemplateDO template = validateNotifyTemplate(templateCode);
        if (Objects.equals(template.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            log.info("[sendSingleNotify][模版({})已经关闭，无法给用户({}/{})发送]", templateCode, userId, userType);
            return null;
        }
        // 校验站内信模板参数
        validateTemplateParams(template, templateParams);

        // 发送站内信
        String content = notifyTemplateService.formatNotifyTemplateContent(template.getContent(), templateParams);
        return notifyMessageService.createNotifyMessage(userId, userType, template, content, templateParams);
    }

    /**
     * 发送单条站内信给管理后台的用户
     * 当 mobile 为空时，使用 userId 加载对应管理员的手机号
     *
     * @param userId         用户 Id
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleNotifyToAdmin(Long userId, String templateCode, Map<String, Object> templateParams) {
        return sendSingleNotify(userId, UserTypeEnum.ADMIN.getValue(), templateCode, templateParams);
    }

    /**
     * 发送单条站内信给用户 APP 的用户
     * 当 mobile 为空时，使用 userId 加载对应会员的手机号
     *
     * @param userId         用户 Id
     * @param templateCode   站内信模板 Id
     * @param templateParams 站内信模板参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleNotifyToMember(Long userId, String templateCode, Map<String, Object> templateParams) {
        return sendSingleNotify(userId, UserTypeEnum.MEMBER.getValue(), templateCode, templateParams);
    }

    /**
     * 校验站内信模板
     *
     * @param templateCode 站内信模板编码
     * @return 站内信模板
     */
    @VisibleForTesting
    public SystemNotifyTemplateDO validateNotifyTemplate(String templateCode) {
        // 获取站内信模板。考虑到效率，从缓存中获取
        SystemNotifyTemplateDO template = notifyTemplateService.getNotifyTemplateByCodeFromCache(templateCode);
        // 站内信模板不存在
        if (template == null) {
            throw exception(NOTICE_NOT_FOUND);
        }
        return template;
    }

    /**
     * 校验站内信模板参数
     *
     * @param template       站内信模板
     * @param templateParams 站内信模板参数
     */
    @VisibleForTesting
    public void validateTemplateParams(SystemNotifyTemplateDO template, Map<String, Object> templateParams) {
        template.getParams().forEach(key -> {
            Object value = templateParams.get(key);
            if (value == null) {
                throw exception(NOTIFY_SEND_TEMPLATE_PARAM_MISS, key);
            }
        });
    }
}
