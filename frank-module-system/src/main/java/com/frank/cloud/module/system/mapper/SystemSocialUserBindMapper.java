package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSocialUserBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemSocialUserBindMapper extends BaseMapperX<SystemSocialUserBindDO> {

    default void deleteByUserTypeAndSocialUserId(Integer userType, Long socialUserId) {
        delete(new LambdaQueryWrapperX<SystemSocialUserBindDO>()
                .eq(SystemSocialUserBindDO::getUserType, userType)
                .eq(SystemSocialUserBindDO::getSocialUserId, socialUserId));
    }

    default void deleteByUserTypeAndUserIdAndSocialType(Integer userType, Long userId, Integer socialType) {
        delete(new LambdaQueryWrapperX<SystemSocialUserBindDO>()
                .eq(SystemSocialUserBindDO::getUserType, userType)
                .eq(SystemSocialUserBindDO::getUserId, userId)
                .eq(SystemSocialUserBindDO::getSocialType, socialType));
    }

    default SystemSocialUserBindDO selectByUserTypeAndSocialUserId(Integer userType, Long socialUserId) {
        return selectOne(SystemSocialUserBindDO::getUserType, userType, SystemSocialUserBindDO::getSocialUserId, socialUserId);
    }

    default List<SystemSocialUserBindDO> selectListByUserIdAndUserType(Long userId, Integer userType) {
        return selectList(new LambdaQueryWrapperX<SystemSocialUserBindDO>()
                .eq(SystemSocialUserBindDO::getUserId, userId)
                .eq(SystemSocialUserBindDO::getUserType, userType));
    }

    default SystemSocialUserBindDO selectByUserIdAndUserTypeAndSocialType(Long userId, Integer userType, Integer socialType) {
        return selectOne(new LambdaQueryWrapperX<SystemSocialUserBindDO>()
                .eq(SystemSocialUserBindDO::getUserId, userId)
                .eq(SystemSocialUserBindDO::getUserType, userType)
                .eq(SystemSocialUserBindDO::getSocialType, socialType));
    }
}
