package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.SeckillActivityDO;
import com.frank.cloud.module.promotion.entity.SeckillProductDO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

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

    /**
     * 获取秒杀活动
     *
     * @param id 秒杀活动 Id
     * @return 秒杀活动
     */
    SeckillActivityDO getSeckillActivity(Long id);

    /**
     * 通过秒杀活动 Id 获取秒杀活动商品
     *
     * @param activityId 秒杀活动 Id
     * @return 秒杀活动商品
     */
    List<SeckillProductDO> getSeckillProductListByActivityId(Long activityId);

    /**
     * 通过秒杀活动 Ids 获取秒杀活动商品
     *
     * @param activityIds 秒杀活动 Ids
     * @return 秒杀活动商品
     */
    List<SeckillProductDO> getSeckillProductListByActivityIds(Collection<Long> activityIds);

    /**
     * 获取秒杀活动分页列表
     *
     * @param pageVO 秒杀活动分页请求
     * @return 秒杀活动分页列表
     */
    PageResult<SeckillActivityDO> getSeckillActivityPage(@Valid SeckillActivityPageReqVO pageVO);

    /**
     * 通过秒杀活动 Ids 获取秒杀活动列表
     *
     * @param ids 秒杀活动 Ids
     * @return 秒杀活动列表
     */
    List<SeckillActivityDO> getSeckillActivityListByIds(List<Long> ids);
}
