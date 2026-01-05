package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.BannerDO;
import com.frank.cloud.module.promotion.entity.convert.BannerConvert;
import com.frank.cloud.module.promotion.entity.vo.BannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.BannerPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.BannerUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.BannerMapper;
import com.frank.cloud.module.promotion.service.BannerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BANNER_NOT_EXISTS;

@Service
public class BannerServiceImpl implements BannerService {

    @Resource
    private BannerMapper bannerMapper;

    /**
     * 创建 Banner
     *
     * @param createReqVO 创建 Banner 请求
     * @return Banner Id
     */
    @Override
    public Long createBanner(BannerCreateReqVO createReqVO) {
        // 插入
        BannerDO banner = BannerConvert.INSTANCE.convert(createReqVO);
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
    public void updateBanner(BannerUpdateReqVO updateReqVO) {
        // 校验 Banner 是否存在
        validateBannerExists(updateReqVO.getId());
        // 更新
        BannerDO updateObj = BannerConvert.INSTANCE.convert(updateReqVO);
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
    public BannerDO getBanner(Long id) {
        return bannerMapper.selectById(id);
    }

    /**
     * 获取 Banner 分页列表
     *
     * @param pageVO Banner 分页请求
     * @return Banner 分页列表
     */
    @Override
    public PageResult<BannerDO> getBannerPage(BannerPageReqVO pageVO) {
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
