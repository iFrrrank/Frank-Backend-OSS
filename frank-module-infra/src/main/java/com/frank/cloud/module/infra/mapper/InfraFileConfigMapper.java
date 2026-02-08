package com.frank.cloud.module.infra.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.infra.entity.InfraFileConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InfraFileConfigMapper extends BaseMapperX<InfraFileConfigDO> {

    default InfraFileConfigDO selectByMaster() {
        return selectOne(InfraFileConfigDO::getMaster, true);
    }

    default PageResult<InfraFileConfigDO> selectPage(InfraFileConfigPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<InfraFileConfigDO>()
                .likeIfPresent(InfraFileConfigDO::getName, pageReqVO.getName())
                .eqIfPresent(InfraFileConfigDO::getStorage, pageReqVO.getStorage())
                .betweenIfPresent(InfraFileConfigDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(InfraFileConfigDO::getId));
    }
}
