package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.NotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.NotifyTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.NotifyTemplateSaveReqVO;

import javax.validation.Valid;

public interface NotifyTemplateService {

    /**
     * 创建站内信模版
     *
     * @param createReqVO 创建站内信模版请求
     * @return 站内信模版 Id
     */
    Long createNotifyTemplate(@Valid NotifyTemplateSaveReqVO createReqVO);

    /**
     * 更新站内信模版
     *
     * @param updateReqVO 更新站内信模版请求
     */
    void updateNotifyTemplate(@Valid NotifyTemplateSaveReqVO updateReqVO);

    /**
     * 删除站内信模版
     *
     * @param id 站内信模版 Id
     */
    void deleteNotifyTemplate(Long id);

    /**
     * 获取站内信模版
     *
     * @param id 站内信模版 Id
     * @return 站内信模版
     */
    NotifyTemplateDO getNotifyTemplate(Long id);

    /**
     * 获取站内信模版分页列表
     *
     * @param pageReqVO 站内信模版分页请求
     * @return 站内信模版分页列表
     */
    PageResult<NotifyTemplateDO> getNotifyTemplatePage(NotifyTemplatePageReqVO pageReqVO);
}
