package com.frank.cloud.module.product.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.product.entity.FavoriteDO;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.vo.FavoriteRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface FavoriteConvert {

    FavoriteConvert INSTANCE = Mappers.getMapper(FavoriteConvert.class);

    default PageResult<FavoriteRespVO> convertPage(PageResult<FavoriteDO> pageResult, List<SpuDO> spuList) {
        Map<Long, SpuDO> spuMap = convertMap(spuList, SpuDO::getId);
        List<FavoriteRespVO> voList = CollectionUtils.convertList(pageResult.getList(), favorite -> {
            SpuDO spu = spuMap.get(favorite.getSpuId());
            return convert02(spu, favorite);
        });
        return new PageResult<>(voList, pageResult.getTotal());
    }

    @Mapping(target = "id", source = "favorite.id")
    @Mapping(target = "userId", source = "favorite.userId")
    @Mapping(target = "spuId", source = "favorite.spuId")
    @Mapping(target = "createTime", source = "favorite.createTime")
    FavoriteRespVO convert02(SpuDO spu, FavoriteDO favorite);
}
