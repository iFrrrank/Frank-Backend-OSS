package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.promotion.entity.CombinationActivityDO;
import com.frank.cloud.module.promotion.entity.CombinationProductDO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationProductBaseVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationProductRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CombinationActivityConvert {

    CombinationActivityConvert INSTANCE = Mappers.getMapper(CombinationActivityConvert.class);

    CombinationActivityDO convert(CombinationActivityCreateReqVO bean);

    CombinationActivityDO convert(CombinationActivityUpdateReqVO bean);

    CombinationProductDO convert(CombinationActivityDO activity, CombinationProductBaseVO product);

    CombinationActivityRespVO convert(CombinationActivityDO bean);

    default CombinationActivityRespVO convert(CombinationActivityDO activity, List<CombinationProductDO> products) {
        return convert(activity).setProducts(convertList(products));
    }

    List<CombinationProductRespVO> convertList(List<CombinationProductDO> productDOs);

    default List<CombinationProductDO> convertList(List<? extends CombinationProductBaseVO> products, CombinationActivityDO activity) {
        return CollectionUtils.convertList(products, item -> convert(activity, item).setActivityStatus(activity.getStatus()));
    }
}
