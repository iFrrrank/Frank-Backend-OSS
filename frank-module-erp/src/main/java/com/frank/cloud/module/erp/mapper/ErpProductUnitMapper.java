package com.frank.cloud.module.erp.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.erp.entity.ErpProductUnitDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductUnitPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ErpProductUnitMapper extends BaseMapperX<ErpProductUnitDO> {

    default ErpProductUnitDO selectByName(String name) {
        return selectOne(ErpProductUnitDO::getName, name);
    }

    default PageResult<ErpProductUnitDO> selectPage(ErpProductUnitPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductUnitDO>()
                .likeIfPresent(ErpProductUnitDO::getName, reqVO.getName())
                .eqIfPresent(ErpProductUnitDO::getStatus, reqVO.getStatus())
                .orderByDesc(ErpProductUnitDO::getId));
    }

    default List<ErpProductUnitDO> selectListByStatus(Integer status) {
        return selectList(ErpProductUnitDO::getStatus, status);
    }
}
