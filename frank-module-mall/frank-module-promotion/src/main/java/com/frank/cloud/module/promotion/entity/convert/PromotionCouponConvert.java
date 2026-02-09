package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.CouponStatusEnum;
import com.frank.cloud.module.enums.CouponTemplateValidityTypeEnum;
import com.frank.cloud.module.promotion.entity.PromotionCouponDO;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageItemRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

@Mapper
public interface PromotionCouponConvert {

    PromotionCouponConvert INSTANCE = Mappers.getMapper(PromotionCouponConvert.class);

    PageResult<PromotionCouponPageItemRespVO> convertPage(PageResult<PromotionCouponDO> page);

    default PromotionCouponDO convert(PromotionCouponTemplateDO template, Long userId) {
        PromotionCouponDO coupon = new PromotionCouponDO()
                .setTemplateId(template.getId())
                .setName(template.getName())
                .setTakeType(template.getTakeType())
                .setUsePrice(template.getUsePrice())
                .setProductScope(template.getProductScope())
                .setProductScopeValues(template.getProductScopeValues())
                .setDiscountType(template.getDiscountType())
                .setDiscountPercent(template.getDiscountPercent())
                .setDiscountPrice(template.getDiscountPrice())
                .setDiscountLimitPrice(template.getDiscountLimitPrice())
                .setStatus(CouponStatusEnum.UNUSED.getStatus())
                .setUserId(userId);
        if (CouponTemplateValidityTypeEnum.DATE.getType().equals(template.getValidityType())) {
            coupon.setValidStartTime(template.getValidStartTime());
            coupon.setValidEndTime(template.getValidEndTime());
        } else if (CouponTemplateValidityTypeEnum.TERM.getType().equals(template.getValidityType())) {
            coupon.setValidStartTime(LocalDateTime.now().plusDays(template.getFixedStartTerm()));
            coupon.setValidEndTime(coupon.getValidStartTime().plusDays(template.getFixedEndTerm()));
        }
        return coupon;
    }
}
