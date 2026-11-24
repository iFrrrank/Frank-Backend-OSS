package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.system.entity.SystemSmsChannelDO;
import com.frank.cloud.module.system.entity.SystemSmsTemplateDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.framework.mq.SystemSmsSendProducer;
import com.frank.cloud.module.system.framework.sms.core.client.SystemSmsClient;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SystemSmsReceiveRespDTO;
import com.frank.cloud.module.system.service.SystemSmsChannelService;
import com.frank.cloud.module.system.service.SystemSmsLogService;
import com.frank.cloud.module.system.service.SystemSmsSendService;
import com.frank.cloud.module.system.service.SystemSmsTemplateService;
import com.frank.cloud.module.system.service.SystemUserService;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_SEND_MOBILE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_SEND_MOBILE_TEMPLATE_PARAM_MISS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_SEND_TEMPLATE_NOT_EXISTS;

@Service
@Slf4j
public class SystemSmsSendServiceImpl implements SystemSmsSendService {

    @Resource
    private SystemSmsChannelService smsChannelService;

    @Resource
    private SystemSmsLogService smsLogService;

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemSmsTemplateService smsTemplateService;

    @Resource
    private SystemSmsSendProducer smsSendProducer;

    /**
     * 短信接收结果
     *
     * @param channelCode 渠道编码
     * @param text        结果内容
     * @throws Throwable 处理失败时，抛出异常
     */
    @Override
    public void receiveSmsStatus(String channelCode, String text) throws Throwable {
        // 获取渠道对应的 SystemSmsClient 客户端
        SystemSmsClient smsClient = smsChannelService.getSystemSmsClient(channelCode);
        Assert.notNull(smsClient, "短信客户端({}) 不存在", channelCode);
        // 解析内容
        List<SystemSmsReceiveRespDTO> receiveResults = smsClient.parseSmsReceiveStatus(text);
        if (CollUtil.isEmpty(receiveResults)) {
            return;
        }
        // 更新短信日志的接收结果. 因为量一般不大，所以先使用 for 循环更新
        receiveResults.forEach(result -> smsLogService.updateSmsReceiveResult(result.getLogId(),
                result.getSuccess(), result.getReceiveTime(), result.getErrorCode(), result.getErrorMsg()));
    }

    /**
     * 发送单条短信给管理后台的用户
     * 当 mobile 为空时，使用 userId 加载对应管理员的手机号
     *
     * @param mobile         手机号
     * @param userId         用户 Id
     * @param templateCode   短信模板 Id
     * @param templateParams 短信模板参数
     * @return 发送日志 Id
     */
    @Override
    @DataPermission(enable = false) // 发送短信时，无需考虑数据权限
    public Long sendSingleSmsToAdmin(String mobile, Long userId, String templateCode, Map<String, Object> templateParams) {
        // 如果 mobile 为空，则加载用户 Id对应的手机号
        if (StrUtil.isEmpty(mobile)) {
            SystemUserDO user = userService.getUser(userId);
            if (user != null) {
                mobile = user.getMobile();
            }
        }
        // 执行发送
        return sendSingleSms(mobile, userId, UserTypeEnum.ADMIN.getValue(), templateCode, templateParams);
    }

    /**
     * 发送单条短信给用户
     *
     * @param mobile         手机号
     * @param userId         用户 Id
     * @param userType       用户类型
     * @param templateCode   短信模板 Id
     * @param templateParams 短信模板参数
     * @return 发送日志 Id
     */
    @Override
    public Long sendSingleSms(String mobile, Long userId, Integer userType, String templateCode, Map<String, Object> templateParams) {
        // 校验短信模板是否合法
        SystemSmsTemplateDO template = validateSmsTemplate(templateCode);
        // 校验短信渠道是否合法
        SystemSmsChannelDO smsChannel = validateSmsChannel(template.getChannelId());

        // 校验手机号码是否存在
        mobile = validateMobile(mobile);
        // 构建有序的模板参数。为什么放在这个位置，是提前保证模板参数的正确性，而不是到了插入发送日志
        List<KeyValue<String, Object>> newTemplateParams = buildTemplateParams(template, templateParams);

        // 创建发送日志。如果模板被禁用，则不发送短信，只记录日志
        Boolean isSend = CommonStatusEnum.ENABLE.getStatus().equals(template.getStatus())
                && CommonStatusEnum.ENABLE.getStatus().equals(smsChannel.getStatus());
        String content = smsTemplateService.formatSmsTemplateContent(template.getContent(), templateParams);
        Long sendLogId = smsLogService.createSmsLog(mobile, userId, userType, isSend, template, content, templateParams);

        // 发送 MQ 消息，异步执行发送短信
        if (isSend) {
            smsSendProducer.sendSystemSmsSendMessage(sendLogId, mobile, template.getChannelId(), template.getApiTemplateId(), newTemplateParams);
        }
        return sendLogId;
    }

    /**
     * 校验短信模板是否合法
     *
     * @param templateCode 短信模板编码
     * @return 短信模板
     */
    @VisibleForTesting
    SystemSmsTemplateDO validateSmsTemplate(String templateCode) {
        // 获取短信模板。考虑到效率，从缓存中获取
        SystemSmsTemplateDO template = smsTemplateService.getSmsTemplateByCodeFromCache(templateCode);
        // 短信模板不存在
        if (template == null) {
            throw exception(SMS_SEND_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验短信渠道是否合法
     *
     * @param channelId 短信渠道 Id
     * @return 短信渠道
     */
    @VisibleForTesting
    SystemSmsChannelDO validateSmsChannel(Long channelId) {
        // 获取短信模板。考虑到效率，从缓存中获取
        SystemSmsChannelDO smsChannelDO = smsChannelService.getSmsChannel(channelId);
        // 短信模板不存在
        if (smsChannelDO == null) {
            throw exception(SMS_CHANNEL_NOT_EXISTS);
        }
        return smsChannelDO;
    }

    /**
     * 校验手机号码是否存在
     *
     * @param mobile 手机号码
     * @return 手机号码
     */
    @VisibleForTesting
    public String validateMobile(String mobile) {
        if (StrUtil.isEmpty(mobile)) {
            throw exception(SMS_SEND_MOBILE_NOT_EXISTS);
        }
        return mobile;
    }

    /**
     * 将参数模板，处理成有序的 KeyValue 数组
     * 原因是，部分短信平台并不是使用 key 作为参数，而是数组下标，例如说 <a href="https://cloud.tencent.com/document/product/382/39023">腾讯云</a>
     *
     * @param template       短信模板
     * @param templateParams 原始参数
     * @return 处理后的参数
     */
    @VisibleForTesting
    List<KeyValue<String, Object>> buildTemplateParams(SystemSmsTemplateDO template, Map<String, Object> templateParams) {
        return template.getParams().stream().map(key -> {
            Object value = templateParams.get(key);
            if (value == null) {
                throw exception(SMS_SEND_MOBILE_TEMPLATE_PARAM_MISS, key);
            }
            return new KeyValue<>(key, value);
        }).collect(Collectors.toList());
    }
}
