package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.CommentDO;
import com.frank.cloud.module.product.entity.vo.CommentPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommentMapper extends BaseMapperX<CommentDO> {

    default PageResult<CommentDO> selectPage(CommentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CommentDO>()
                .likeIfPresent(CommentDO::getUserNickname, reqVO.getUserNickname())
                .eqIfPresent(CommentDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(CommentDO::getSpuId, reqVO.getSpuId())
                .eqIfPresent(CommentDO::getScores, reqVO.getScores())
                .eqIfPresent(CommentDO::getReplyStatus, reqVO.getReplyStatus())
                .betweenIfPresent(CommentDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(CommentDO::getSpuName, reqVO.getSpuName())
                .orderByDesc(CommentDO::getId));
    }
}
