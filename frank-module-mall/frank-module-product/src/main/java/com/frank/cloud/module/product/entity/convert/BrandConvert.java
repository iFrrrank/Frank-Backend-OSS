package com.frank.cloud.module.product.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.BrandDO;
import com.frank.cloud.module.product.entity.vo.BrandCreateReqVO;
import com.frank.cloud.module.product.entity.vo.BrandRespVO;
import com.frank.cloud.module.product.entity.vo.BrandSimpleRespVO;
import com.frank.cloud.module.product.entity.vo.BrandUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BrandConvert {

    BrandConvert INSTANCE = Mappers.getMapper(BrandConvert.class);

    BrandDO convert(BrandCreateReqVO bean);

    BrandDO convert(BrandUpdateReqVO bean);

    BrandRespVO convert(BrandDO bean);

    List<BrandSimpleRespVO> convertList1(List<BrandDO> list);

    PageResult<BrandRespVO> convertPage(PageResult<BrandDO> page);

    List<BrandRespVO> convertList(List<BrandDO> list);
}
