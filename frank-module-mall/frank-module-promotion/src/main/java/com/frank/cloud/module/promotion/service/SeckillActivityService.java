package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.SeckillActivityCreateReqVO;

import javax.validation.Valid;

public interface SeckillActivityService {

    /**
     * 创建秒杀活动
     *
     * @param createReqVO 创建秒杀活动请求
     * @return 秒杀活动 Id
     */
    Long createSeckillActivity(@Valid SeckillActivityCreateReqVO createReqVO);
}
