package com.frank.cloud.module.product.entity.convert;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.vo.SkuRespVO;
import com.frank.cloud.module.product.entity.vo.SpuRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;

@Mapper
public interface SpuConvert {

    SpuConvert INSTANCE = Mappers.getMapper(SpuConvert.class);

    default SpuRespVO convert(SpuDO spu, List<SkuDO> skus) {
        SpuRespVO spuVO = BeanUtils.toBean(spu, SpuRespVO.class);
        spuVO.setSkus(BeanUtils.toBean(skus, SkuRespVO.class));
        return spuVO;
    }

    default List<SpuRespVO> convertForSpuDetailRespListVO(List<SpuDO> spus, List<SkuDO> skus) {
        Map<Long, List<SkuDO>> skuMultiMap = convertMultiMap(skus, SkuDO::getSpuId);
        return CollectionUtils.convertList(spus, spu -> convert(spu, skuMultiMap.get(spu.getId())));
    }
}
