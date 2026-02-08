package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.QueryWrapperX;
import com.frank.cloud.module.system.entity.SystemNotifyMessageDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessageMyPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessagePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemNotifyMessageMapper extends BaseMapperX<SystemNotifyMessageDO> {

    default PageResult<SystemNotifyMessageDO> selectPage(SystemNotifyMessagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemNotifyMessageDO>()
                .eqIfPresent(SystemNotifyMessageDO::getUserId, reqVO.getUserId())
                .eqIfPresent(SystemNotifyMessageDO::getUserType, reqVO.getUserType())
                .likeIfPresent(SystemNotifyMessageDO::getTemplateCode, reqVO.getTemplateCode())
                .eqIfPresent(SystemNotifyMessageDO::getTemplateType, reqVO.getTemplateType())
                .betweenIfPresent(SystemNotifyMessageDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemNotifyMessageDO::getId));
    }

    default PageResult<SystemNotifyMessageDO> selectPage(SystemNotifyMessageMyPageReqVO reqVO, Long userId, Integer userType) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemNotifyMessageDO>()
                .eqIfPresent(SystemNotifyMessageDO::getReadStatus, reqVO.getReadStatus())
                .betweenIfPresent(SystemNotifyMessageDO::getCreateTime, reqVO.getCreateTime())
                .eq(SystemNotifyMessageDO::getUserId, userId)
                .eq(SystemNotifyMessageDO::getUserType, userType)
                .orderByDesc(SystemNotifyMessageDO::getId));
    }

    default void updateListRead(Collection<Long> ids, Long userId, Integer userType) {
        update(new SystemNotifyMessageDO().setReadStatus(true).setReadTime(LocalDateTime.now()),
                new LambdaQueryWrapperX<SystemNotifyMessageDO>()
                        .in(SystemNotifyMessageDO::getId, ids)
                        .eq(SystemNotifyMessageDO::getUserId, userId)
                        .eq(SystemNotifyMessageDO::getUserType, userType)
                        .eq(SystemNotifyMessageDO::getReadStatus, false));
    }

    default void updateListRead(Long userId, Integer userType) {
        update(new SystemNotifyMessageDO().setReadStatus(true).setReadTime(LocalDateTime.now()),
                new LambdaQueryWrapperX<SystemNotifyMessageDO>()
                        .eq(SystemNotifyMessageDO::getUserId, userId)
                        .eq(SystemNotifyMessageDO::getUserType, userType)
                        .eq(SystemNotifyMessageDO::getReadStatus, false));
    }

    default List<SystemNotifyMessageDO> selectUnreadListByUserIdAndUserType(Long userId, Integer userType, Integer size) {
        return selectList(new QueryWrapperX<SystemNotifyMessageDO>() // 由于要使用 limitN 语句，所以只能用 QueryWrapperX
                .eq("user_id", userId)
                .eq("user_type", userType)
                .eq("read_status", false)
                .orderByDesc("id").limitN(size));
    }

    default Long selectUnreadCountByUserIdAndUserType(Long userId, Integer userType) {
        return selectCount(new LambdaQueryWrapperX<SystemNotifyMessageDO>()
                .eq(SystemNotifyMessageDO::getReadStatus, false)
                .eq(SystemNotifyMessageDO::getUserId, userId)
                .eq(SystemNotifyMessageDO::getUserType, userType));
    }
}
