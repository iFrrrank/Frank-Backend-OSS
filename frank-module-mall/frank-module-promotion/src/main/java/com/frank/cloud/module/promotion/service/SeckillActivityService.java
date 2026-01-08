package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.SeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityUpdateReqVO;

import javax.validation.Valid;

public interface SeckillActivityService {

    /**
     * 创建秒杀活动
     *
     * @param createReqVO 创建秒杀活动请求
     * @return 秒杀活动 Id
     */
    Long createSeckillActivity(@Valid SeckillActivityCreateReqVO createReqVO);

    /**
     * 更新秒杀活动
     *
     * @param updateReqVO 更新秒杀活动请求
     */
    void updateSeckillActivity(@Valid SeckillActivityUpdateReqVO updateReqVO);

    /**
     * 关闭秒杀活动
     *
     * @param id 秒杀活动 Id
     */
    void closeSeckillActivity(Long id);

    /**
     * 删除秒杀活动
     *
     * @param id 秒杀活动 Id
     */
    void deleteSeckillActivity(Long id);
}
