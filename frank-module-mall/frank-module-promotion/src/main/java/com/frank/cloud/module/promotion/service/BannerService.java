package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.BannerDO;
import com.frank.cloud.module.promotion.entity.vo.BannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.BannerPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.BannerUpdateReqVO;

import javax.validation.Valid;

public interface BannerService {

    /**
     * 创建 Banner
     *
     * @param createReqVO 创建 Banner 请求
     * @return Banner Id
     */
    Long createBanner(@Valid BannerCreateReqVO createReqVO);

    /**
     * 更新 Banner
     *
     * @param updateReqVO 更新 Banner 请求
     */
    void updateBanner(@Valid BannerUpdateReqVO updateReqVO);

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
    BannerDO getBanner(Long id);

    /**
     * 获取 Banner 分页列表
     *
     * @param pageVO Banner 分页请求
     * @return Banner 分页列表
     */
    PageResult<BannerDO> getBannerPage(@Valid BannerPageReqVO pageVO);
}
