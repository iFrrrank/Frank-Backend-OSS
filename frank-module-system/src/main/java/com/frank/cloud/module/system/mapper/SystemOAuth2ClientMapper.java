package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemOAuth2ClientMapper extends BaseMapperX<SystemOAuth2ClientDO> {

    default SystemOAuth2ClientDO selectByClientId(String clientId) {
        return selectOne(SystemOAuth2ClientDO::getClientId, clientId);
    }

    default PageResult<SystemOAuth2ClientDO> selectPage(SystemOAuth2ClientPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemOAuth2ClientDO>()
                .likeIfPresent(SystemOAuth2ClientDO::getName, reqVO.getName())
                .eqIfPresent(SystemOAuth2ClientDO::getStatus, reqVO.getStatus())
                .orderByDesc(SystemOAuth2ClientDO::getId));
    }
}
