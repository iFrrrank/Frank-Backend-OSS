package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponTemplateUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PromotionCouponTemplateService {

    /**
     * 创建优惠劵模板
     *
     * @param createReqVO 创建优惠劵模板请求
     * @return 优惠劵模板 Id
     */
    Long createCouponTemplate(@Valid PromotionCouponTemplateCreateReqVO createReqVO);

    /**
     * 更新优惠劵模板
     *
     * @param updateReqVO 更新优惠劵模板请求
     */
    void updateCouponTemplate(@Valid PromotionCouponTemplateUpdateReqVO updateReqVO);

    /**
     * 更新优惠劵模板状态
     *
     * @param id     优惠劵模板 Id
     * @param status 优惠劵模板状态
     */
    void updateCouponTemplateStatus(Long id, Integer status);

    /**
     * 删除优惠劵模板
     *
     * @param id 优惠劵模板 Id
     */
    void deleteCouponTemplate(Long id);

    /**
     * 更新优惠劵模板数量
     *
     * @param id        优惠劵模板 Id
     * @param incrCount 更新数量
     */
    void updateCouponTemplateTakeCount(Long id, int incrCount);

    /**
     * 获取优惠劵模板
     *
     * @param id 优惠劵模板 Id
     * @return 优惠劵模板
     */
    PromotionCouponTemplateDO getCouponTemplate(Long id);

    /**
     * 获取优惠劵模板分页列表
     *
     * @param pageVO 优惠劵模板分页请求
     * @return 优惠劵模板分页列表
     */
    PageResult<PromotionCouponTemplateDO> getCouponTemplatePage(@Valid PromotionCouponTemplatePageReqVO pageVO);

    /**
     * 获取优惠劵模板列表
     *
     * @param ids 优惠劵模板 Ids
     * @return 优惠劵模板列表
     */
    List<PromotionCouponTemplateDO> getCouponTemplateList(Collection<Long> ids);
}
