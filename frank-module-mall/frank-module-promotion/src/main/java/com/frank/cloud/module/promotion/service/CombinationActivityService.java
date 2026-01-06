package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.CombinationActivityCreateReqVO;

import javax.validation.Valid;

public interface CombinationActivityService {

    /**
     * 创建拼团活动
     *
     * @param createReqVO 创建拼团活动请求
     * @return 拼团活动 Id
     */
    Long createCombinationActivity(@Valid CombinationActivityCreateReqVO createReqVO);
}
