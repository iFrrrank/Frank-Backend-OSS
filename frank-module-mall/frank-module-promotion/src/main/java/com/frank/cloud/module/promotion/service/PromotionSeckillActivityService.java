package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.SeckillValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillProductDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PromotionSeckillActivityService {

    /**
     * 创建秒杀活动
     *
     * @param createReqVO 创建秒杀活动请求
     * @return 秒杀活动 Id
     */
    Long createSeckillActivity(@Valid PromotionSeckillActivityCreateReqVO createReqVO);

    /**
     * 更新秒杀活动
     *
     * @param updateReqVO 更新秒杀活动请求
     */
    void updateSeckillActivity(@Valid PromotionSeckillActivityUpdateReqVO updateReqVO);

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
    PromotionSeckillActivityDO getSeckillActivity(Long id);

    /**
     * 通过秒杀活动 Id 获取秒杀活动商品
     *
     * @param activityId 秒杀活动 Id
     * @return 秒杀活动商品
     */
    List<PromotionSeckillProductDO> getSeckillProductListByActivityId(Long activityId);

    /**
     * 通过秒杀活动 Ids 获取秒杀活动商品
     *
     * @param activityIds 秒杀活动 Ids
     * @return 秒杀活动商品
     */
    List<PromotionSeckillProductDO> getSeckillProductListByActivityIds(Collection<Long> activityIds);

    /**
     * 获取秒杀活动分页列表
     *
     * @param pageVO 秒杀活动分页请求
     * @return 秒杀活动分页列表
     */
    PageResult<PromotionSeckillActivityDO> getSeckillActivityPage(@Valid PromotionSeckillActivityPageReqVO pageVO);

    /**
     * 通过秒杀活动 Ids 获取秒杀活动列表
     *
     * @param ids 秒杀活动 Ids
     * @return 秒杀活动列表
     */
    List<PromotionSeckillActivityDO> getSeckillActivityListByIds(List<Long> ids);

    /**
     * 更新秒杀库存（减少）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    void updateSeckillStockDecr(Long id, Long skuId, Integer count);

    /**
     * 更新秒杀库存（增加）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    void updateSeckillStockIncr(Long id, Long skuId, Integer count);

    /**
     * 校验是否参与秒杀商品
     * 如果校验失败，则抛出业务异常
     *
     * @param activityId 活动 Id
     * @param skuId      SKU Id
     * @param count      扣减的库存数量
     * @return 秒杀活动详情
     */
    SeckillValidateJoinRespDTO validateJoinSeckill(Long activityId, Long skuId, Integer count);
}
