package com.frank.cloud.module.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

@Mapper
public interface SystemDictDataMapper extends BaseMapperX<SystemDictDataDO> {

    default SystemDictDataDO selectByDictTypeAndValue(String dictType, String value) {
        return selectOne(SystemDictDataDO::getDictType, dictType, SystemDictDataDO::getValue, value);
    }

    default SystemDictDataDO selectByDictTypeAndLabel(String dictType, String label) {
        return selectOne(SystemDictDataDO::getDictType, dictType, SystemDictDataDO::getLabel, label);
    }

    default List<SystemDictDataDO> selectByDictTypeAndValues(String dictType, Collection<String> values) {
        return selectList(new LambdaQueryWrapper<SystemDictDataDO>().eq(SystemDictDataDO::getDictType, dictType)
                .in(SystemDictDataDO::getValue, values));
    }

    default List<SystemDictDataDO> selectListByStatusAndDictType(Integer status, String dictType) {
        return selectList(new LambdaQueryWrapperX<SystemDictDataDO>()
                .eqIfPresent(SystemDictDataDO::getStatus, status)
                .eqIfPresent(SystemDictDataDO::getDictType, dictType));
    }

    default PageResult<SystemDictDataDO> selectPage(SystemDictDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemDictDataDO>()
                .likeIfPresent(SystemDictDataDO::getLabel, reqVO.getLabel())
                .eqIfPresent(SystemDictDataDO::getDictType, reqVO.getDictType())
                .eqIfPresent(SystemDictDataDO::getStatus, reqVO.getStatus())
                .orderByDesc(Arrays.asList(SystemDictDataDO::getDictType, SystemDictDataDO::getSort)));
    }

    default long selectCountByDictType(String dictType) {
        return selectCount(SystemDictDataDO::getDictType, dictType);
    }
}
