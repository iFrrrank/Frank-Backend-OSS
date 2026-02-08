package com.frank.cloud.module.infra.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.infra.entity.InfraConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InfraConfigMapper extends BaseMapperX<InfraConfigDO> {

    default InfraConfigDO selectByKey(String key) {
        return selectOne(InfraConfigDO::getConfigKey, key);
    }

    default PageResult<InfraConfigDO> selectPage(InfraConfigPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<InfraConfigDO>()
                .likeIfPresent(InfraConfigDO::getName, pageReqVO.getName())
                .likeIfPresent(InfraConfigDO::getConfigKey, pageReqVO.getKey())
                .eqIfPresent(InfraConfigDO::getType, pageReqVO.getType())
                .betweenIfPresent(InfraConfigDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(InfraConfigDO::getId));
    }
}
