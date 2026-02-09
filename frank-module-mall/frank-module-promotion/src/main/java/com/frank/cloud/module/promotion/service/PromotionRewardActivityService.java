package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionRewardActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityUpdateReqVO;

import javax.validation.Valid;

public interface PromotionRewardActivityService {

    /**
     * 创建满减送活动
     *
     * @param createReqVO 创建满减送活动请求
     * @return 满减送活动 Id
     */
    Long createRewardActivity(@Valid PromotionRewardActivityCreateReqVO createReqVO);

    /**
     * 更新满减送活动
     *
     * @param updateReqVO 更新满减送活动请求
     */
    void updateRewardActivity(@Valid PromotionRewardActivityUpdateReqVO updateReqVO);

    /**
     * 关闭满减送活动
     *
     * @param id 满减送活动 Id
     */
    void closeRewardActivity(Long id);

    /**
     * 删除满减送活动
     *
     * @param id 满减送活动 Id
     */
    void deleteRewardActivity(Long id);

    /**
     * 获取满减送活动
     *
     * @param id 满减送活动 Id
     * @return 满减送活动
     */
    PromotionRewardActivityDO getRewardActivity(Long id);

    /**
     * 获取满减送活动分页列表
     *
     * @param pageVO 满减送活动分页请求
     * @return 满减送活动分页列表
     */
    PageResult<PromotionRewardActivityDO> getRewardActivityPage(@Valid PromotionRewardActivityPageReqVO pageVO);
}
