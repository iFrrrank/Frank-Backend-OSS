package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemDictTypeDO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypePageReqVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface SystemDictTypeMapper extends BaseMapperX<SystemDictTypeDO> {

    default SystemDictTypeDO selectByType(String type) {
        return selectOne(SystemDictTypeDO::getType, type);
    }

    default SystemDictTypeDO selectByName(String name) {
        return selectOne(SystemDictTypeDO::getName, name);
    }

    default PageResult<SystemDictTypeDO> selectPage(SystemDictTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemDictTypeDO>()
                .likeIfPresent(SystemDictTypeDO::getName, reqVO.getName())
                .likeIfPresent(SystemDictTypeDO::getType, reqVO.getType())
                .eqIfPresent(SystemDictTypeDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(SystemDictTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemDictTypeDO::getId));
    }

    @Update("UPDATE system_dict_type SET deleted = 1, deleted_time = #{deletedTime} WHERE id = #{id}")
    void updateToDelete(@Param("id") Long id, @Param("deletedTime") LocalDateTime deletedTime);
}
