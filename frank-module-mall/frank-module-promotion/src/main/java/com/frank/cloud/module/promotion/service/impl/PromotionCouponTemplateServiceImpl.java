package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.enums.CouponTakeTypeEnum;
import com.frank.cloud.module.enums.PromotionProductScopeEnum;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCouponTemplateConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionCouponTemplateMapper;
import com.frank.cloud.module.promotion.service.PromotionCouponTemplateService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_TOTAL_COUNT_TOO_SMALL;

@Service
public class PromotionCouponTemplateServiceImpl implements PromotionCouponTemplateService {

    @Resource
    private PromotionCouponTemplateMapper couponTemplateMapper;

    @Resource
    private ProductCategoryApi productCategoryApi;

    @Resource
    private ProductSpuApi productSpuApi;

    /**
     * 创建优惠劵模板
     *
     * @param createReqVO 创建优惠劵模板请求
     * @return 优惠劵模板 Id
     */
    @Override
    public Long createCouponTemplate(PromotionCouponTemplateCreateReqVO createReqVO) {
        // 校验商品范围
        validateProductScope(createReqVO.getProductScope(), createReqVO.getProductScopeValues());
        // 插入
        PromotionCouponTemplateDO couponTemplate = PromotionCouponTemplateConvert.INSTANCE.convert(createReqVO).setStatus(CommonStatusEnum.ENABLE.getStatus());
        couponTemplateMapper.insert(couponTemplate);
        // 返回
        return couponTemplate.getId();
    }

    /**
     * 更新优惠劵模板
     *
     * @param updateReqVO 更新优惠劵模板请求
     */
    @Override
    public void updateCouponTemplate(PromotionCouponTemplateUpdateReqVO updateReqVO) {
        // 校验优惠券模板是否存在
        PromotionCouponTemplateDO couponTemplate = validateCouponTemplateExists(updateReqVO.getId());
        // 校验发放数量不能过小（仅在 CouponTakeTypeEnum.USER 用户领取时）
        if (CouponTakeTypeEnum.isUser(couponTemplate.getTakeType())
                && ObjUtil.notEqual(couponTemplate.getTakeLimitCount(), PromotionCouponTemplateDO.TAKE_LIMIT_COUNT_MAX)
                && updateReqVO.getTotalCount() < couponTemplate.getTakeCount()) {
            throw exception(COUPON_TEMPLATE_TOTAL_COUNT_TOO_SMALL, couponTemplate.getTakeCount());
        }
        // 校验商品范围
        validateProductScope(updateReqVO.getProductScope(), updateReqVO.getProductScopeValues());

        // 更新
        PromotionCouponTemplateDO updateObj = PromotionCouponTemplateConvert.INSTANCE.convert(updateReqVO);
        couponTemplateMapper.updateById(updateObj);
    }

    /**
     * 更新优惠劵模板状态
     *
     * @param id     优惠劵模板 Id
     * @param status 优惠劵模板状态
     */
    @Override
    public void updateCouponTemplateStatus(Long id, Integer status) {
        // 校验优惠券模板是否存在
        validateCouponTemplateExists(id);
        // 更新
        couponTemplateMapper.updateById(new PromotionCouponTemplateDO().setId(id).setStatus(status));
    }

    /**
     * 删除优惠劵模板
     *
     * @param id 优惠劵模板 Id
     */
    @Override
    public void deleteCouponTemplate(Long id) {
        // 校验优惠券模板是否存在
        validateCouponTemplateExists(id);
        // 删除
        couponTemplateMapper.deleteById(id);
    }

    /**
     * 更新优惠劵模板数量
     *
     * @param id        优惠劵模板 Id
     * @param incrCount 更新数量
     */
    @Override
    public void updateCouponTemplateTakeCount(Long id, int incrCount) {
        int updateCount = couponTemplateMapper.updateTakeCount(id, incrCount);
        if (updateCount == 0) {
            throw exception(COUPON_TEMPLATE_NOT_ENOUGH);
        }
    }

    /**
     * 获取优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 优惠劵模板
     */
    @Override
    public PromotionCouponTemplateDO getCouponTemplate(Long id) {
        return couponTemplateMapper.selectById(id);
    }

    /**
     * 获取优惠劵模板分页列表
     *
     * @param pageVO 优惠劵模板分页请求
     * @return 优惠劵模板分页列表
     */
    @Override
    public PageResult<PromotionCouponTemplateDO> getCouponTemplatePage(PromotionCouponTemplatePageReqVO pageVO) {
        return couponTemplateMapper.selectPage(pageVO);
    }

    /**
     * 获取优惠劵模板列表
     *
     * @param ids 优惠劵模板 Ids
     * @return 优惠劵模板列表
     */
    @Override
    public List<PromotionCouponTemplateDO> getCouponTemplateList(Collection<Long> ids) {
        return couponTemplateMapper.selectByIds(ids);
    }

    /**
     * 校验商品范围
     *
     * @param productScope       商品范围
     * @param productScopeValues 商品范围值
     */
    private void validateProductScope(Integer productScope, List<Long> productScopeValues) {
        if (Objects.equals(PromotionProductScopeEnum.SPU.getScope(), productScope)) {
            productSpuApi.validateSpuList(productScopeValues).checkError();
        } else if (Objects.equals(PromotionProductScopeEnum.CATEGORY.getScope(), productScope)) {
            productCategoryApi.validateCategoryList(productScopeValues).checkError();
        }
    }

    /**
     * 校验优惠券模板是否存在
     *
     * @param id 优惠券模板 Id
     * @return 优惠券模板
     */
    private PromotionCouponTemplateDO validateCouponTemplateExists(Long id) {
        PromotionCouponTemplateDO couponTemplate = couponTemplateMapper.selectById(id);
        if (couponTemplate == null) {
            throw exception(COUPON_TEMPLATE_NOT_EXISTS);
        }
        return couponTemplate;
    }
}
