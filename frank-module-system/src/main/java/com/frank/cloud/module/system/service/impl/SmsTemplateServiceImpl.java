package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SmsChannelDO;
import com.frank.cloud.module.system.entity.SmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SmsTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SmsTemplateSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClient;
import com.frank.cloud.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;
import com.frank.cloud.module.system.mapper.SmsTemplateMapper;
import com.frank.cloud.module.system.service.SmsChannelService;
import com.frank.cloud.module.system.service.SmsTemplateService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_API_AUDIT_CHECKING;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_API_AUDIT_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_API_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_API_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_TEMPLATE_NOT_EXISTS;

@Service
public class SmsTemplateServiceImpl implements SmsTemplateService {

    /**
     * 正则表达式，匹配 {} 中的变量
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*?)}");

    @Resource
    private SmsTemplateMapper smsTemplateMapper;

    @Resource
    private SmsChannelService smsChannelService;

    /**
     * 创建短信模板
     *
     * @param createReqVO 创建短信模板请求
     * @return 短信模板 Id
     */
    @Override
    public Long createSmsTemplate(SmsTemplateSaveReqVO createReqVO) {
        // 校验短信渠道
        SmsChannelDO channelDO = validateSmsChannel(createReqVO.getChannelId());
        // 校验短信编码是否重复
        validateSmsTemplateCodeDuplicate(null, createReqVO.getCode());
        // 校验短信模板
        validateApiTemplate(createReqVO.getChannelId(), createReqVO.getApiTemplateId());

        // 插入
        SmsTemplateDO template = BeanUtils.toBean(createReqVO, SmsTemplateDO.class);
        template.setParams(parseTemplateContentParams(template.getContent()));
        template.setChannelCode(channelDO.getCode());
        smsTemplateMapper.insert(template);
        // 返回
        return template.getId();
    }

    /**
     * 更新短信模板
     *
     * @param updateReqVO 更新信息
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.SMS_TEMPLATE, allEntries = true)
    public void updateSmsTemplate(SmsTemplateSaveReqVO updateReqVO) {
        // 校验短信模板是否存在
        validateSmsTemplateExists(updateReqVO.getId());
        // 校验短信渠道
        SmsChannelDO channelDO = validateSmsChannel(updateReqVO.getChannelId());
        // 校验短信编码是否重复
        validateSmsTemplateCodeDuplicate(updateReqVO.getId(), updateReqVO.getCode());
        // 校验短信模板
        validateApiTemplate(updateReqVO.getChannelId(), updateReqVO.getApiTemplateId());

        // 更新
        SmsTemplateDO updateObj = BeanUtils.toBean(updateReqVO, SmsTemplateDO.class);
        updateObj.setParams(parseTemplateContentParams(updateObj.getContent()));
        updateObj.setChannelCode(channelDO.getCode());
        smsTemplateMapper.updateById(updateObj);
    }

    /**
     * 删除短信模板
     *
     * @param id 短信模板 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.SMS_TEMPLATE, allEntries = true)
    public void deleteSmsTemplate(Long id) {
        // 校验短信模板是否存在
        validateSmsTemplateExists(id);
        // 更新
        smsTemplateMapper.deleteById(id);
    }

    /**
     * 获取短信模板
     *
     * @param id 短信模板 Id
     * @return 短信模板
     */
    @Override
    public SmsTemplateDO getSmsTemplate(Long id) {
        return smsTemplateMapper.selectById(id);
    }

    /**
     * 获取短信模板分页列表
     *
     * @param pageReqVO 分页请求
     * @return 短信模板分页列表
     */
    @Override
    public PageResult<SmsTemplateDO> getSmsTemplatePage(SmsTemplatePageReqVO pageReqVO) {
        return smsTemplateMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定短信渠道下的短信模板数量
     *
     * @param channelId 短信渠道 Id
     * @return 短信模板数量
     */
    @Override
    public Long getSmsTemplateCountByChannelId(Long channelId) {
        return smsTemplateMapper.selectCountByChannelId(channelId);
    }

    /**
     * 从缓存中获取短信模板
     *
     * @param templateCode 短信模板编码
     * @return 短信模板
     */
    @Override
    @Cacheable(cacheNames = RedisKeyConstants.SMS_TEMPLATE, key = "#code", unless = "#result == null")
    public SmsTemplateDO getSmsTemplateByCodeFromCache(String templateCode) {
        return smsTemplateMapper.selectByCode(templateCode);
    }

    /**
     * 格式化短信内容
     *
     * @param content        短信模板内容
     * @param templateParams 短信内容参数
     * @return 格式化后的短信
     */
    @Override
    public String formatSmsTemplateContent(String content, Map<String, Object> templateParams) {
        return StrUtil.format(content, templateParams);
    }

    /**
     * 校验短信渠道
     *
     * @param channelId 短信渠道 Id
     * @return 短信渠道
     */
    @VisibleForTesting
    public SmsChannelDO validateSmsChannel(Long channelId) {
        SmsChannelDO channelDO = smsChannelService.getSmsChannel(channelId);
        if (channelDO == null) {
            throw exception(SMS_CHANNEL_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(channelDO.getStatus())) {
            throw exception(SMS_CHANNEL_DISABLE);
        }
        return channelDO;
    }

    /**
     * 校验短信模板编码是否重复
     *
     * @param id   短信模板 Id
     * @param code 短信模板编码
     */
    @VisibleForTesting
    public void validateSmsTemplateCodeDuplicate(Long id, String code) {
        SmsTemplateDO template = smsTemplateMapper.selectByCode(code);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(SMS_TEMPLATE_CODE_DUPLICATE, code);
        }
        if (!template.getId().equals(id)) {
            throw exception(SMS_TEMPLATE_CODE_DUPLICATE, code);
        }
    }

    /**
     * 校验 API 短信平台的模板是否有效
     *
     * @param channelId     短信渠道 Id
     * @param apiTemplateId API 模板 Id
     */
    @VisibleForTesting
    void validateApiTemplate(Long channelId, String apiTemplateId) {
        // 获取短信模板
        SmsClient smsClient = smsChannelService.getSmsClient(channelId);
        Assert.notNull(smsClient, String.format("短信客户端(%d) 不存在", channelId));
        SmsTemplateRespDTO template;
        try {
            template = smsClient.getSmsTemplate(apiTemplateId);
        } catch (Throwable ex) {
            throw exception(SMS_TEMPLATE_API_ERROR, ExceptionUtil.getRootCauseMessage(ex));
        }
        // 校验短信模版
        if (template == null) {
            throw exception(SMS_TEMPLATE_API_NOT_FOUND);
        }
        if (Objects.equals(template.getAuditStatus(), SmsTemplateAuditStatusEnum.CHECKING.getStatus())) {
            throw exception(SMS_TEMPLATE_API_AUDIT_CHECKING);
        }
        if (Objects.equals(template.getAuditStatus(), SmsTemplateAuditStatusEnum.FAIL.getStatus())) {
            throw exception(SMS_TEMPLATE_API_AUDIT_FAIL, template.getAuditReason());
        }
        Assert.equals(template.getAuditStatus(), SmsTemplateAuditStatusEnum.SUCCESS.getStatus(), String.format("短信模板(%s) 审核状态(%d) 不正确", apiTemplateId, template.getAuditStatus()));
    }

    /**
     * 将短信模板内容转换为短信模板参数
     *
     * @param content 短信模板内容
     * @return 短信模板参数
     */
    @VisibleForTesting
    List<String> parseTemplateContentParams(String content) {
        return ReUtil.findAllGroup1(PATTERN_PARAMS, content);
    }

    /**
     * 校验短信模板是否存在
     *
     * @param id 短信模板 Id
     */
    private void validateSmsTemplateExists(Long id) {
        if (smsTemplateMapper.selectById(id) == null) {
            throw exception(SMS_TEMPLATE_NOT_EXISTS);
        }
    }
}
