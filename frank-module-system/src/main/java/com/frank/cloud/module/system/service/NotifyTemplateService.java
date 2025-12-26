package com.frank.cloud.module.system.service;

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
}
