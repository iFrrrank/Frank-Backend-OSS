package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSocialClientDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemSocialClientMapper extends BaseMapperX<SystemSocialClientDO> {

    default SystemSocialClientDO selectBySocialTypeAndUserType(Integer socialType, Integer userType) {
        return selectOne(SystemSocialClientDO::getSocialType, socialType, SystemSocialClientDO::getUserType, userType);
    }

    default PageResult<SystemSocialClientDO> selectPage(SystemSocialClientPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemSocialClientDO>()
                .likeIfPresent(SystemSocialClientDO::getName, reqVO.getName())
                .eqIfPresent(SystemSocialClientDO::getSocialType, reqVO.getSocialType())
                .eqIfPresent(SystemSocialClientDO::getUserType, reqVO.getUserType())
                .likeIfPresent(SystemSocialClientDO::getClientId, reqVO.getClientId())
                .eqIfPresent(SystemSocialClientDO::getStatus, reqVO.getStatus())
                .orderByDesc(SystemSocialClientDO::getId));
    }
}
