package com.frank.cloud.module.product.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.product.entity.BrandDO;
import com.frank.cloud.module.product.entity.vo.BrandListReqVO;
import com.frank.cloud.module.product.entity.vo.BrandPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BrandMapper extends BaseMapperX<BrandDO> {

    default BrandDO selectByName(String name) {
        return selectOne(BrandDO::getName, name);
    }

    default List<BrandDO> selectListByStatus(Integer status) {
        return selectList(BrandDO::getStatus, status);
    }

    default PageResult<BrandDO> selectPage(BrandPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BrandDO>()
                .likeIfPresent(BrandDO::getName, reqVO.getName())
                .eqIfPresent(BrandDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BrandDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BrandDO::getId));
    }

    default List<BrandDO> selectList(BrandListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BrandDO>().likeIfPresent(BrandDO::getName, reqVO.getName()));
    }
}
