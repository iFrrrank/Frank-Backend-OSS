package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * FMS 凭证字 Mapper
 */
@Mapper
public interface FmsVoucherWordMapper extends BaseMapperX<FmsVoucherWordDO> {

    default List<FmsVoucherWordDO> selectListByAccountSetId(Long accountSetId) {
        return selectList(new LambdaQueryWrapperX<FmsVoucherWordDO>()
                .eq(FmsVoucherWordDO::getAccountSetId, accountSetId)
                .orderByAsc(FmsVoucherWordDO::getSort)
                .orderByAsc(FmsVoucherWordDO::getId));
    }

    default FmsVoucherWordDO selectByAccountSetIdAndName(Long accountSetId, String name) {
        return selectOne(FmsVoucherWordDO::getAccountSetId, accountSetId,
                FmsVoucherWordDO::getName, name);
    }

    default FmsVoucherWordDO selectDefaultByAccountSetId(Long accountSetId) {
        return selectFirstOne(FmsVoucherWordDO::getAccountSetId, accountSetId,
                FmsVoucherWordDO::getDefaultStatus, true);
    }

    default FmsVoucherWordDO selectLastByAccountSetId(Long accountSetId) {
        return selectLastOne(new LambdaQueryWrapperX<FmsVoucherWordDO>()
                .eq(FmsVoucherWordDO::getAccountSetId, accountSetId)
                .orderByAsc(FmsVoucherWordDO::getSort)
                .orderByAsc(FmsVoucherWordDO::getId));
    }
}
