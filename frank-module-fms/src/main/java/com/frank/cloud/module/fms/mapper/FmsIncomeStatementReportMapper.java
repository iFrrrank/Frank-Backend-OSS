package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.fms.entity.FmsIncomeStatementReportDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * FMS 利润表数据 Mapper
 */
@Mapper
public interface FmsIncomeStatementReportMapper extends BaseMapperX<FmsIncomeStatementReportDO> {

    default List<FmsIncomeStatementReportDO> selectListByPeriod(Long accountSetId,
                                                                Integer fromPeriod, Integer toPeriod, Integer type) {
        return selectList(new LambdaQueryWrapperX<FmsIncomeStatementReportDO>()
                .eq(FmsIncomeStatementReportDO::getAccountSetId, accountSetId)
                .eq(FmsIncomeStatementReportDO::getFromPeriod, fromPeriod)
                .eq(FmsIncomeStatementReportDO::getToPeriod, toPeriod)
                .eq(FmsIncomeStatementReportDO::getType, type)
                .orderByAsc(FmsIncomeStatementReportDO::getSort)
                .orderByAsc(FmsIncomeStatementReportDO::getId));
    }
}
