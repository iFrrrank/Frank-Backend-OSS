package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.FavoriteDO;
import com.frank.cloud.module.product.entity.vo.FavoritePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FavoriteMapper extends BaseMapperX<FavoriteDO> {

    default PageResult<FavoriteDO> selectPageByUserId(FavoritePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FavoriteDO>()
                .eqIfPresent(FavoriteDO::getUserId, reqVO.getUserId())
                .orderByDesc(FavoriteDO::getId));
    }
}
