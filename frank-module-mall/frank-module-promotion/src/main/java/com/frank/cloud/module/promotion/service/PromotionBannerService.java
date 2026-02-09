package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBannerDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerUpdateReqVO;

import javax.validation.Valid;

public interface PromotionBannerService {

    /**
     * 创建 Banner
     *
     * @param createReqVO 创建 Banner 请求
     * @return Banner Id
     */
    Long createBanner(@Valid PromotionBannerCreateReqVO createReqVO);

    /**
     * 更新 Banner
     *
     * @param updateReqVO 更新 Banner 请求
     */
    void updateBanner(@Valid PromotionBannerUpdateReqVO updateReqVO);

    /**
     * 删除 Banner
     *
     * @param id Banner Id
     */
    void deleteBanner(Long id);

    /**
     * 获取 Banner
     *
     * @param id Banner Id
     * @return Banner
     */
    PromotionBannerDO getBanner(Long id);

    /**
     * 获取 Banner 分页列表
     *
     * @param pageVO Banner 分页请求
     * @return Banner 分页列表
     */
    PageResult<PromotionBannerDO> getBannerPage(@Valid PromotionBannerPageReqVO pageVO);
}
