package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.enums.FmsClosingTypeEnum;
import com.frank.cloud.module.fms.entity.FmsClosingSchemeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * FMS 结账方案 Mapper
 */
@Mapper
public interface FmsClosingSchemeMapper extends BaseMapperX<FmsClosingSchemeDO> {

    default FmsClosingSchemeDO selectByAccountSetIdAndType(Long accountSetId, Integer type) {
        return selectOne(new LambdaQueryWrapperX<FmsClosingSchemeDO>()
                .eq(FmsClosingSchemeDO::getAccountSetId, accountSetId)
                .eq(FmsClosingSchemeDO::getType, type));
    }

    default FmsClosingSchemeDO selectByIdAndAccountSetId(Long id, Long accountSetId) {
        return selectOne(new LambdaQueryWrapperX<FmsClosingSchemeDO>()
                .eq(FmsClosingSchemeDO::getId, id)
                .eq(FmsClosingSchemeDO::getAccountSetId, accountSetId));
    }

    default List<FmsClosingSchemeDO> selectListByAccountSetId(Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsClosingSchemeDO>()
                .eq(FmsClosingSchemeDO::getAccountSetId, accountSetId)
                .orderByAsc(FmsClosingSchemeDO::getType)
                .orderByAsc(FmsClosingSchemeDO::getId));
    }

    default List<FmsClosingSchemeDO> selectPeriodEndListByAccountSetId(Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsClosingSchemeDO>()
                .eq(FmsClosingSchemeDO::getAccountSetId, accountSetId)
                .and(wrapper -> wrapper.ne(FmsClosingSchemeDO::getType,
                                FmsClosingTypeEnum.REGULAR.getType())
                        .or().eq(FmsClosingSchemeDO::getPeriodEnd, true))
                .orderByAsc(FmsClosingSchemeDO::getType)
                .orderByAsc(FmsClosingSchemeDO::getId));
    }

    default Long selectCountByAccountSetIdAndVoucherWordId(
            Long accountSetId, Long voucherWordId) {
        return selectCount(new LambdaQueryWrapperX<FmsClosingSchemeDO>()
                .eq(FmsClosingSchemeDO::getAccountSetId, accountSetId)
                .eq(FmsClosingSchemeDO::getVoucherWordId, voucherWordId));
    }
}
