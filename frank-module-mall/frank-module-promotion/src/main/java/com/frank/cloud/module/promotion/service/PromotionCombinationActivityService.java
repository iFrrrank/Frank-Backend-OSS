package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PromotionCombinationActivityService {

    /**
     * 创建拼团活动
     *
     * @param createReqVO 创建拼团活动请求
     * @return 拼团活动 Id
     */
    Long createCombinationActivity(@Valid PromotionCombinationActivityCreateReqVO createReqVO);

    /**
     * 更新拼团活动
     *
     * @param updateReqVO 更新拼团活动请求
     */
    void updateCombinationActivity(@Valid PromotionCombinationActivityUpdateReqVO updateReqVO);

    /**
     * 校验拼团活动是否存在
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    PromotionCombinationActivityDO validateCombinationActivityExists(Long id);

    /**
     * 关闭拼团活动
     *
     * @param id 拼团活动 Id
     */
    void closeCombinationActivityById(Long id);

    /**
     * 删除拼团活动
     *
     * @param id 拼团活动 Id
     */
    void deleteCombinationActivity(Long id);

    /**
     * 获取拼团活动
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    PromotionCombinationActivityDO getCombinationActivity(Long id);

    /**
     * 获取拼团活动商品列表
     *
     * @param activityIds 拼团活动 Ids
     * @return 拼团活动商品列表
     */
    List<PromotionCombinationProductDO> getCombinationProductListByActivityIds(Collection<Long> activityIds);

    /**
     * 获取拼团活动列表
     *
     * @param ids 拼团活动 Ids
     * @return 拼团活动列表
     */
    List<PromotionCombinationActivityDO> getCombinationActivityListByIds(Collection<Long> ids);

    /**
     * 获得拼团活动分页列表
     *
     * @param pageVO 拼团活动分页请求
     * @return 拼团活动分页列表
     */
    PageResult<PromotionCombinationActivityDO> getCombinationActivityPage(@Valid PromotionCombinationActivityPageReqVO pageVO);

    /**
     * 获取指定活动、指定 SKU Id 的商品
     *
     * @param activityId 活动 Id
     * @param skuId      SKU Id
     * @return 活动商品信息
     */
    PromotionCombinationProductDO selectByActivityIdAndSkuId(Long activityId, Long skuId);
}
