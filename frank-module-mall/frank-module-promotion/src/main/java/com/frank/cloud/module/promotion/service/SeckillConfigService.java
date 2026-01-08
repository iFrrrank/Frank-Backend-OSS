package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.SeckillConfigCreateReqVO;

import javax.validation.Valid;

public interface SeckillConfigService {

    /**
     * 创建秒杀配置
     *
     * @param createReqVO 创建秒杀配置请求
     * @return 秒杀配置 Id
     */
    Long createSeckillConfig(@Valid SeckillConfigCreateReqVO createReqVO);
}
