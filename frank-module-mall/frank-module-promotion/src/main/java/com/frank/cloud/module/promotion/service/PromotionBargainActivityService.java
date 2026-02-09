package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.List;
import java.util.Set;

public interface PromotionBargainActivityService {

    /**
     * 创建砍价活动
     *
     * @param createReqVO 创建砍价活动请求
     * @return 砍价活动 Id
     */
    Long createBargainActivity(@Valid PromotionBargainActivityCreateReqVO createReqVO);

    /**
     * 更新砍价活动
     *
     * @param updateReqVO 更新砍价活动请求
     */
    void updateBargainActivity(@Valid PromotionBargainActivityUpdateReqVO updateReqVO);

    /**
     * 关闭砍价活动
     *
     * @param id 砍价活动 Id
     */
    void closeBargainActivityById(Long id);

    /**
     * 删除砍价活动
     *
     * @param id 砍价活动 Id
     */
    void deleteBargainActivity(Long id);

    /**
     * 获取砍价活动
     *
     * @param id 砍价活动 Id
     * @return 砍价活动
     */
    PromotionBargainActivityDO getBargainActivity(Long id);

    /**
     * 获取砍价活动分页列表
     *
     * @param pageVO 砍价活动分页请求
     * @return 砍价活动分页列表
     */
    PageResult<PromotionBargainActivityDO> getBargainActivityPage(@Valid PromotionBargainActivityPageReqVO pageVO);

    /**
     * 获取砍价活动列表
     *
     * @param ids 砍价活动 Ids
     * @return 砍价活动列表
     */
    List<PromotionBargainActivityDO> getBargainActivityList(Set<Long> ids);
}
