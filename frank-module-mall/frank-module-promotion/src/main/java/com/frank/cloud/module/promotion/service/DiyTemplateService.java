package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.DiyTemplateCreateReqVO;

import javax.validation.Valid;

public interface DiyTemplateService {

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    Long createDiyTemplate(@Valid DiyTemplateCreateReqVO createReqVO);
}
