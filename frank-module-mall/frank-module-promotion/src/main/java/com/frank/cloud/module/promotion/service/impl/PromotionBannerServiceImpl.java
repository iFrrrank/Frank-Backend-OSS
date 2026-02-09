package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBannerDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBannerConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBannerUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionBannerMapper;
import com.frank.cloud.module.promotion.service.PromotionBannerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BANNER_NOT_EXISTS;

@Service
public class PromotionBannerServiceImpl implements PromotionBannerService {

    @Resource
    private PromotionBannerMapper bannerMapper;

    /**
     * 创建 Banner
     *
     * @param createReqVO 创建 Banner 请求
     * @return Banner Id
     */
    @Override
    public Long createBanner(PromotionBannerCreateReqVO createReqVO) {
        // 插入
        PromotionBannerDO banner = PromotionBannerConvert.INSTANCE.convert(createReqVO);
        bannerMapper.insert(banner);
        // 返回
        return banner.getId();
    }

    /**
     * 更新 Banner
     *
     * @param updateReqVO 更新 Banner 请求
     */
    @Override
    public void updateBanner(PromotionBannerUpdateReqVO updateReqVO) {
        // 校验 Banner 是否存在
        validateBannerExists(updateReqVO.getId());
        // 更新
        PromotionBannerDO updateObj = PromotionBannerConvert.INSTANCE.convert(updateReqVO);
        bannerMapper.updateById(updateObj);
    }

    /**
     * 删除 Banner
     *
     * @param id Banner Id
     */
    @Override
    public void deleteBanner(Long id) {
        // 校验 Banner 是否存在
        validateBannerExists(id);
        // 删除
        bannerMapper.deleteById(id);
    }

    /**
     * 获取 Banner
     *
     * @param id Banner Id
     * @return Banner
     */
    @Override
    public PromotionBannerDO getBanner(Long id) {
        return bannerMapper.selectById(id);
    }

    /**
     * 获取 Banner 分页列表
     *
     * @param pageVO Banner 分页请求
     * @return Banner 分页列表
     */
    @Override
    public PageResult<PromotionBannerDO> getBannerPage(PromotionBannerPageReqVO pageVO) {
        return bannerMapper.selectPage(pageVO);
    }

    /**
     * 校验 Banner 是否存在
     *
     * @param id Banner Id
     */
    private void validateBannerExists(Long id) {
        if (bannerMapper.selectById(id) == null) {
            throw exception(BANNER_NOT_EXISTS);
        }
    }
}
