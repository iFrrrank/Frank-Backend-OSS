package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.promotion.entity.SeckillActivityDO;
import com.frank.cloud.module.promotion.entity.SeckillProductDO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityDetailRespVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillProductBaseVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillProductRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SeckillActivityConvert {

    SeckillActivityConvert INSTANCE = Mappers.getMapper(SeckillActivityConvert.class);

    SeckillActivityDO convert(SeckillActivityCreateReqVO bean);

    SeckillActivityDO convert(SeckillActivityUpdateReqVO bean);

    SeckillProductDO convert(SeckillActivityDO activity, SeckillProductBaseVO product);

    default SeckillActivityDetailRespVO convert(SeckillActivityDO activity, List<SeckillProductDO> products) {
        return convert1(activity).setProducts(convertList2(products));
    }

    SeckillActivityDetailRespVO convert1(SeckillActivityDO activity);

    default List<SeckillProductDO> convertList(List<? extends SeckillProductBaseVO> products, SeckillActivityDO activity) {
        return CollectionUtils.convertList(products, item -> convert(activity, item).setActivityStatus(activity.getStatus()));
    }

    List<SeckillProductRespVO> convertList2(List<SeckillProductDO> list);
}
