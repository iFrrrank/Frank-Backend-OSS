package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.SeckillConfigCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillConfigUpdateReqVO;

import javax.validation.Valid;

public interface SeckillConfigService {

    /**
     * 创建秒杀配置
     *
     * @param createReqVO 创建秒杀配置请求
     * @return 秒杀配置 Id
     */
    Long createSeckillConfig(@Valid SeckillConfigCreateReqVO createReqVO);

    /**
     * 更新秒杀配置
     *
     * @param updateReqVO 更新秒杀配置请求
     */
    void updateSeckillConfig(@Valid SeckillConfigUpdateReqVO updateReqVO);
}
