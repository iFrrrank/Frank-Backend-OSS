package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CouponDO;
import com.frank.cloud.module.promotion.entity.vo.CouponPageItemRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CouponConvert {

    CouponConvert INSTANCE = Mappers.getMapper(CouponConvert.class);

    PageResult<CouponPageItemRespVO> convertPage(PageResult<CouponDO> page);
}
