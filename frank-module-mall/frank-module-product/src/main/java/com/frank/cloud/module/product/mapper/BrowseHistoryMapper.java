package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.BrowseHistoryDO;
import com.frank.cloud.module.product.entity.BrowseHistoryPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BrowseHistoryMapper extends BaseMapperX<BrowseHistoryDO> {

    default PageResult<BrowseHistoryDO> selectPage(BrowseHistoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BrowseHistoryDO>()
                .eqIfPresent(BrowseHistoryDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BrowseHistoryDO::getUserIsDeleted, reqVO.getUserDeleted())
                .eqIfPresent(BrowseHistoryDO::getSpuId, reqVO.getSpuId())
                .betweenIfPresent(BrowseHistoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BrowseHistoryDO::getId));
    }
}
