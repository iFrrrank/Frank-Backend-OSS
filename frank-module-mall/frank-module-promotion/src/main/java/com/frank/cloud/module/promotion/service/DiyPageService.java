package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;

import javax.validation.Valid;

public interface DiyPageService {

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    Long createDiyPage(@Valid DiyPageCreateReqVO createReqVO);
}
