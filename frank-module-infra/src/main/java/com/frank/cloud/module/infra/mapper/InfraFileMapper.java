package com.frank.cloud.module.infra.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.infra.entity.InfraFileDO;
import com.frank.cloud.module.infra.entity.vo.InfraFilePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InfraFileMapper extends BaseMapperX<InfraFileDO> {

    default PageResult<InfraFileDO> selectPage(InfraFilePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<InfraFileDO>()
                .likeIfPresent(InfraFileDO::getPath, pageReqVO.getPath())
                .likeIfPresent(InfraFileDO::getType, pageReqVO.getType())
                .betweenIfPresent(InfraFileDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(InfraFileDO::getId));
    }
}
