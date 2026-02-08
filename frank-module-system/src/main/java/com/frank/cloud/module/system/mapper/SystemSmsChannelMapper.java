package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemSmsChannelMapper extends BaseMapperX<SystemSmsChannelDO> {

    default SystemSmsChannelDO selectByCode(String code) {
        return selectOne(SystemSmsChannelDO::getCode, code);
    }

    default PageResult<SystemSmsChannelDO> selectPage(SystemSmsChannelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemSmsChannelDO>()
                .likeIfPresent(SystemSmsChannelDO::getSignature, reqVO.getSignature())
                .eqIfPresent(SystemSmsChannelDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(SystemSmsChannelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemSmsChannelDO::getId));
    }
}
