package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.promotion.entity.PromotionDiscountActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionDiscountProductDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionDiscountActivityConvert {

    PromotionDiscountActivityConvert INSTANCE = Mappers.getMapper(PromotionDiscountActivityConvert.class);

    PromotionDiscountActivityDO convert(PromotionDiscountActivityCreateReqVO bean);

    PromotionDiscountActivityDO convert(PromotionDiscountActivityUpdateReqVO bean);

    default PromotionDiscountActivityRespVO convert(PromotionDiscountActivityDO activity, List<PromotionDiscountProductDO> products) {
        return BeanUtils.toBean(activity, PromotionDiscountActivityRespVO.class).setProducts(convertList(products));
    }

    List<PromotionDiscountActivityBaseVO.Product> convertList(List<PromotionDiscountProductDO> list);

    PageResult<PromotionDiscountActivityRespVO> convertPage(PageResult<PromotionDiscountActivityDO> page);

    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    default PageResult<PromotionDiscountActivityRespVO> convertPage(PageResult<PromotionDiscountActivityDO> page, List<PromotionDiscountProductDO> discountProductDOList) {
        PageResult<PromotionDiscountActivityRespVO> pageResult = convertPage(page);
        pageResult.getList().forEach(item -> item.setProducts(convertList(discountProductDOList)));
        return pageResult;
    }
}
