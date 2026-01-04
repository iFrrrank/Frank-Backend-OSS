package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.PropertyValueDO;
import com.frank.cloud.module.product.entity.vo.PropertyValuePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface PropertyValueMapper extends BaseMapperX<PropertyValueDO> {

    default Integer selectCountByPropertyId(Long propertyId) {
        return selectCount(PropertyValueDO::getPropertyId, propertyId).intValue();
    }

    default void deleteByPropertyId(Long propertyId) {
        delete(new LambdaQueryWrapperX<PropertyValueDO>().eq(PropertyValueDO::getPropertyId, propertyId));
    }

    default PropertyValueDO selectByName(Long propertyId, String name) {
        return selectOne(new LambdaQueryWrapperX<PropertyValueDO>()
                .eq(PropertyValueDO::getPropertyId, propertyId)
                .eq(PropertyValueDO::getName, name));
    }

    default PageResult<PropertyValueDO> selectPage(PropertyValuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PropertyValueDO>()
                .eqIfPresent(PropertyValueDO::getPropertyId, reqVO.getPropertyId())
                .likeIfPresent(PropertyValueDO::getName, reqVO.getName())
                .orderByDesc(PropertyValueDO::getId));
    }

    default List<PropertyValueDO> selectListByPropertyId(Collection<Long> propertyIds) {
        return selectList(new LambdaQueryWrapperX<PropertyValueDO>().inIfPresent(PropertyValueDO::getPropertyId, propertyIds));
    }
}
