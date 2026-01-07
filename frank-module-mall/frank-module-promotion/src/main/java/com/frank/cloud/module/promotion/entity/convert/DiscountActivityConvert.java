package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.promotion.entity.DiscountActivityDO;
import com.frank.cloud.module.promotion.entity.DiscountProductDO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityBaseVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DiscountActivityConvert {

    DiscountActivityConvert INSTANCE = Mappers.getMapper(DiscountActivityConvert.class);

    DiscountActivityDO convert(DiscountActivityCreateReqVO bean);

    DiscountActivityDO convert(DiscountActivityUpdateReqVO bean);

    default DiscountActivityRespVO convert(DiscountActivityDO activity, List<DiscountProductDO> products) {
        return BeanUtils.toBean(activity, DiscountActivityRespVO.class).setProducts(convertList(products));
    }

    List<DiscountActivityBaseVO.Product> convertList(List<DiscountProductDO> list);

    PageResult<DiscountActivityRespVO> convertPage(PageResult<DiscountActivityDO> page);

    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    default PageResult<DiscountActivityRespVO> convertPage(PageResult<DiscountActivityDO> page, List<DiscountProductDO> discountProductDOList) {
        PageResult<DiscountActivityRespVO> pageResult = convertPage(page);
        pageResult.getList().forEach(item -> item.setProducts(convertList(discountProductDOList)));
        return pageResult;
    }
}
