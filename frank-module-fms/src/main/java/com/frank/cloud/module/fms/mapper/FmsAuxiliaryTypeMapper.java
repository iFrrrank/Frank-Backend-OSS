package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * FMS 辅助核算类别 Mapper
 */
@Mapper
public interface FmsAuxiliaryTypeMapper extends BaseMapperX<FmsAuxiliaryTypeDO> {

    default List<FmsAuxiliaryTypeDO> selectListByAccountSetId(Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsAuxiliaryTypeDO>()
                .eq(FmsAuxiliaryTypeDO::getAccountSetId, accountSetId)
                .orderByAsc(FmsAuxiliaryTypeDO::getType)
                .orderByAsc(FmsAuxiliaryTypeDO::getId));
    }

    default List<FmsAuxiliaryTypeDO> selectListByIdsAndAccountSetId(
            Collection<Long> ids, Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsAuxiliaryTypeDO>()
                .in(FmsAuxiliaryTypeDO::getId, ids)
                .eq(FmsAuxiliaryTypeDO::getAccountSetId, accountSetId));
    }

    default FmsAuxiliaryTypeDO selectByAccountSetIdAndName(Long accountSetId, String name) {
        return selectOne(new LambdaQueryWrapperX<FmsAuxiliaryTypeDO>()
                .eq(FmsAuxiliaryTypeDO::getAccountSetId, accountSetId)
                .eq(FmsAuxiliaryTypeDO::getName, name));
    }
}
