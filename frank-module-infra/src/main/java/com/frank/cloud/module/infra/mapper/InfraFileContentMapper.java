package com.frank.cloud.module.infra.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.infra.entity.InfraFileContentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface InfraFileContentMapper extends BaseMapperX<InfraFileContentDO> {

    default void deleteByConfigIdAndPath(Long configId, String path) {
        this.delete(new LambdaQueryWrapper<InfraFileContentDO>().eq(InfraFileContentDO::getConfigId, configId).eq(InfraFileContentDO::getPath, path));
    }

    default List<InfraFileContentDO> selectListByConfigIdAndPath(Long configId, String path) {
        return selectList(new LambdaQueryWrapper<InfraFileContentDO>().eq(InfraFileContentDO::getConfigId, configId).eq(InfraFileContentDO::getPath, path));
    }
}
