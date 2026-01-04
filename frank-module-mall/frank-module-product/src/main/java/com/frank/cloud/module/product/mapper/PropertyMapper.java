package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.PropertyDO;
import com.frank.cloud.module.product.entity.vo.PropertyPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PropertyMapper extends BaseMapperX<PropertyDO> {

    default PropertyDO selectByName(String name) {
        return selectOne(PropertyDO::getName, name);
    }

    default PageResult<PropertyDO> selectPage(PropertyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PropertyDO>()
                .likeIfPresent(PropertyDO::getName, reqVO.getName())
                .betweenIfPresent(PropertyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PropertyDO::getId));
    }
}
