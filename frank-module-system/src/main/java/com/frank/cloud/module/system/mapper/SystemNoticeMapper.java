package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemNoticeDO;
import com.frank.cloud.module.system.entity.vo.SystemNoticePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemNoticeMapper extends BaseMapperX<SystemNoticeDO> {

    default PageResult<SystemNoticeDO> selectPage(SystemNoticePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemNoticeDO>()
                .likeIfPresent(SystemNoticeDO::getTitle, reqVO.getTitle())
                .eqIfPresent(SystemNoticeDO::getStatus, reqVO.getStatus())
                .orderByDesc(SystemNoticeDO::getId));
    }
}
