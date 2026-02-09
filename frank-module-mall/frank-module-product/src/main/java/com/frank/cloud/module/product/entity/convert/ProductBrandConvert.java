package com.frank.cloud.module.product.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrandDO;
import com.frank.cloud.module.product.entity.vo.ProductBrandCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandRespVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandSimpleRespVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ProductBrandConvert {

    ProductBrandConvert INSTANCE = Mappers.getMapper(ProductBrandConvert.class);

    ProductBrandDO convert(ProductBrandCreateReqVO bean);

    ProductBrandDO convert(ProductBrandUpdateReqVO bean);

    ProductBrandRespVO convert(ProductBrandDO bean);

    List<ProductBrandSimpleRespVO> convertList1(List<ProductBrandDO> list);

    PageResult<ProductBrandRespVO> convertPage(PageResult<ProductBrandDO> page);

    List<ProductBrandRespVO> convertList(List<ProductBrandDO> list);
}
