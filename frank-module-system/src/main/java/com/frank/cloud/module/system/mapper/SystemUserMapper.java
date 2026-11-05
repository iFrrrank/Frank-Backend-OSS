package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.SystemUserPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemUserMapper extends BaseMapperX<SystemUserDO> {

    default SystemUserDO selectByUsername(String username) {
        return selectOne(SystemUserDO::getUsername, username);
    }

    default SystemUserDO selectByMobile(String mobile) {
        return selectOne(SystemUserDO::getMobile, mobile);
    }

    default SystemUserDO selectByEmail(String email) {
        return selectOne(SystemUserDO::getEmail, email);
    }

    default PageResult<SystemUserDO> selectPage(SystemUserPageReqVO reqVO, Collection<Long> deptIds) {
        return selectPage(reqVO, deptIds, null);
    }

    default PageResult<SystemUserDO> selectPage(SystemUserPageReqVO reqVO, Collection<Long> deptIds, Collection<Long> userIds) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemUserDO>()
                .likeIfPresent(SystemUserDO::getUsername, reqVO.getUsername())
                .likeIfPresent(SystemUserDO::getMobile, reqVO.getMobile())
                .eqIfPresent(SystemUserDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(SystemUserDO::getCreateTime, reqVO.getCreateTime())
                .inIfPresent(SystemUserDO::getDeptId, deptIds)
                .inIfPresent(SystemUserDO::getId, userIds)
                .orderByDesc(SystemUserDO::getId));
    }

    default List<SystemUserDO> selectListByNickname(String nickname) {
        return selectList(new LambdaQueryWrapperX<SystemUserDO>().like(SystemUserDO::getNickname, nickname));
    }

    default List<SystemUserDO> selectListByStatus(Integer status) {
        return selectListByStatusAndDeptId(status, null);
    }

    default List<SystemUserDO> selectListByStatusAndDeptId(Integer status, Long deptId) {
        return selectList(new LambdaQueryWrapperX<SystemUserDO>()
                .eq(SystemUserDO::getStatus, status)
                .eqIfPresent(SystemUserDO::getDeptId, deptId));
    }

    default List<SystemUserDO> selectListByDeptIds(Collection<Long> deptIds) {
        return selectList(SystemUserDO::getDeptId, deptIds);
    }
}
