package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.RewardActivityCreateReqVO;

import javax.validation.Valid;

public interface RewardActivityService {

    /**
     * 创建满减送活动
     *
     * @param createReqVO 创建满减送活动请求
     * @return 满减送活动 Id
     */
    Long createRewardActivity(@Valid RewardActivityCreateReqVO createReqVO);
}
