package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.fms.entity.FmsCurrencyDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * FMS 币种 Mapper
 */
@Mapper
public interface FmsCurrencyMapper extends BaseMapperX<FmsCurrencyDO> {

    default FmsCurrencyDO selectByAccountSetIdAndCode(Long accountSetId, String code) {
        return selectOne(FmsCurrencyDO::getAccountSetId, accountSetId,
                FmsCurrencyDO::getCode, code);
    }

    default FmsCurrencyDO selectByIdAndAccountSetId(Long id, Long accountSetId) {
        return selectOne(FmsCurrencyDO::getId, id,
                FmsCurrencyDO::getAccountSetId, accountSetId);
    }

    default List<FmsCurrencyDO> selectListByAccountSetId(Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsCurrencyDO>()
                .eq(FmsCurrencyDO::getAccountSetId, accountSetId)
                .orderByDesc(FmsCurrencyDO::getStandard)
                .orderByAsc(FmsCurrencyDO::getId));
    }

    default List<FmsCurrencyDO> selectListByIdsAndAccountSetId(
            Collection<Long> ids, Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsCurrencyDO>()
                .in(FmsCurrencyDO::getId, ids)
                .eq(FmsCurrencyDO::getAccountSetId, accountSetId));
    }
}
