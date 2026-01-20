package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.bpm.entity.UserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserGroupMapper extends BaseMapperX<UserGroupDO> {

    default PageResult<UserGroupDO> selectPage(UserGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UserGroupDO>()
                .likeIfPresent(UserGroupDO::getName, reqVO.getName())
                .eqIfPresent(UserGroupDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(UserGroupDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UserGroupDO::getId));
    }

    default List<UserGroupDO> selectListByStatus(Integer status) {
        return selectList(UserGroupDO::getStatus, status);
    }
}
