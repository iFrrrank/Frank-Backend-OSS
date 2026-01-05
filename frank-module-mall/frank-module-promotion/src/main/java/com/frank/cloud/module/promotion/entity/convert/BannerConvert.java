package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.BannerDO;
import com.frank.cloud.module.promotion.entity.vo.BannerCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.BannerRespVO;
import com.frank.cloud.module.promotion.entity.vo.BannerUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BannerConvert {

    BannerConvert INSTANCE = Mappers.getMapper(BannerConvert.class);

    BannerDO convert(BannerCreateReqVO createReqVO);

    BannerDO convert(BannerUpdateReqVO updateReqVO);

    BannerRespVO convert(BannerDO banner);

    PageResult<BannerRespVO> convertPage(PageResult<BannerDO> pageResult);
}
