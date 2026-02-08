package com.frank.cloud.module.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSocialUserDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemSocialUserMapper extends BaseMapperX<SystemSocialUserDO> {

    default SystemSocialUserDO selectByTypeAndCodeAnState(Integer type, String code, String state) {
        return selectOne(new LambdaQueryWrapper<SystemSocialUserDO>()
                .eq(SystemSocialUserDO::getType, type)
                .eq(SystemSocialUserDO::getCode, code)
                .eq(SystemSocialUserDO::getState, state));
    }

    default SystemSocialUserDO selectByTypeAndOpenid(Integer type, String openid) {
        return selectOne(new LambdaQueryWrapper<SystemSocialUserDO>()
                .eq(SystemSocialUserDO::getType, type)
                .eq(SystemSocialUserDO::getOpenid, openid));
    }

    default PageResult<SystemSocialUserDO> selectPage(SystemSocialUserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemSocialUserDO>()
                .eqIfPresent(SystemSocialUserDO::getType, reqVO.getType())
                .likeIfPresent(SystemSocialUserDO::getNickname, reqVO.getNickname())
                .likeIfPresent(SystemSocialUserDO::getOpenid, reqVO.getOpenid())
                .betweenIfPresent(SystemSocialUserDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemSocialUserDO::getId));
    }
}
