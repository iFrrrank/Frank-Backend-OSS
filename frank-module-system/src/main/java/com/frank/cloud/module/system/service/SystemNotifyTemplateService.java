package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

public interface SystemNotifyTemplateService {

    /**
     * 创建站内信模版
     *
     * @param createReqVO 创建站内信模版请求
     * @return 站内信模版 Id
     */
    Long createNotifyTemplate(@Valid SystemNotifyTemplateSaveReqVO createReqVO);

    /**
     * 更新站内信模版
     *
     * @param updateReqVO 更新站内信模版请求
     */
    void updateNotifyTemplate(@Valid SystemNotifyTemplateSaveReqVO updateReqVO);

    /**
     * 删除站内信模版
     *
     * @param id 站内信模版 Id
     */
    void deleteNotifyTemplate(Long id);

    /**
     * 批量删除站内信模版
     *
     * @param ids 站内信模版 Ids
     */
    void deleteNotifyTemplateList(List<Long> ids);

    /**
     * 获取站内信模版
     *
     * @param id 站内信模版 Id
     * @return 站内信模版
     */
    SystemNotifyTemplateDO getNotifyTemplate(Long id);

    /**
     * 获取站内信模版分页列表
     *
     * @param pageReqVO 站内信模版分页请求
     * @return 站内信模版分页列表
     */
    PageResult<SystemNotifyTemplateDO> getNotifyTemplatePage(SystemNotifyTemplatePageReqVO pageReqVO);

    /**
     * 格式化站内信模板内容
     *
     * @param content        站内信模板内容
     * @param templateParams 站内信模板参数
     * @return 格式化后的站内信模板
     */
    String formatNotifyTemplateContent(String content, Map<String, Object> templateParams);

    /**
     * 从缓存中获取站内信模板
     *
     * @param code 站内信模板编码
     * @return 站内信模板
     */
    SystemNotifyTemplateDO getNotifyTemplateByCodeFromCache(String code);
}
