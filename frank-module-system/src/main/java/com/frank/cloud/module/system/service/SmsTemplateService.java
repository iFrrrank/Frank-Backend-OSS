package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SmsTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SmsTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.Map;

public interface SmsTemplateService {

    /**
     * 创建短信模板
     *
     * @param createReqVO 创建短信模板请求
     * @return 短信模板 Id
     */
    Long createSmsTemplate(@Valid SmsTemplateSaveReqVO createReqVO);

    /**
     * 更新短信模板
     *
     * @param updateReqVO 更新信息
     */
    void updateSmsTemplate(@Valid SmsTemplateSaveReqVO updateReqVO);

    /**
     * 删除短信模板
     *
     * @param id 短信模板 Id
     */
    void deleteSmsTemplate(Long id);

    /**
     * 获取短信模板
     *
     * @param id 短信模板 Id
     * @return 短信模板
     */
    SmsTemplateDO getSmsTemplate(Long id);

    /**
     * 获取短信模板分页列表
     *
     * @param pageReqVO 分页请求
     * @return 短信模板分页列表
     */
    PageResult<SmsTemplateDO> getSmsTemplatePage(SmsTemplatePageReqVO pageReqVO);

    /**
     * 获取指定短信渠道下的短信模板数量
     *
     * @param channelId 短信渠道 Id
     * @return 短信模板数量
     */
    Long getSmsTemplateCountByChannelId(Long channelId);

    /**
     * 从缓存中获取短信模板
     *
     * @param templateCode 短信模板编码
     * @return 短信模板
     */
    SmsTemplateDO getSmsTemplateByCodeFromCache(String templateCode);

    /**
     * 格式化短信内容
     *
     * @param content        短信模板内容
     * @param templateParams 短信内容参数
     * @return 格式化后的短信
     */
    String formatSmsTemplateContent(String content, Map<String, Object> templateParams);
}
