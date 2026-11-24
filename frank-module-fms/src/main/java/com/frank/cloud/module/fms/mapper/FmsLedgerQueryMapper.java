package com.frank.cloud.module.fms.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.fms.entity.FmsVoucherDO;
import com.frank.cloud.module.fms.entity.FmsVoucherEntryDO;
import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerEntryVO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * FMS 账簿查询 Mapper
 */
@Mapper
public interface FmsLedgerQueryMapper extends BaseMapperX<FmsVoucherEntryDO> {

    default List<FmsLedgerEntryVO> selectEntryListBeforeTime(Long accountSetId, LocalDateTime endTime) {
        return selectJoinList(FmsLedgerEntryVO.class,
                new MPJLambdaWrapperX<FmsVoucherEntryDO>()
                        .selectAs(FmsVoucherEntryDO::getId, FmsLedgerEntryVO::getEntryId)
                        .selectAs(FmsVoucherEntryDO::getVoucherId, FmsLedgerEntryVO::getVoucherId)
                        .selectAs(FmsVoucherEntryDO::getSubjectId, FmsLedgerEntryVO::getSubjectId)
                        .selectAs(FmsVoucherDO::getVoucherTime, FmsLedgerEntryVO::getVoucherTime)
                        .selectAs(FmsVoucherDO::getVoucherNumber, FmsLedgerEntryVO::getVoucherNumber)
                        .selectAs(FmsVoucherWordDO::getName, FmsLedgerEntryVO::getVoucherWordName)
                        .selectAs(FmsVoucherEntryDO::getDigest, FmsLedgerEntryVO::getDigest)
                        .selectAs(FmsVoucherEntryDO::getDebitAmount, FmsLedgerEntryVO::getDebitAmount)
                        .selectAs(FmsVoucherEntryDO::getCreditAmount, FmsLedgerEntryVO::getCreditAmount)
                        .selectAs(FmsVoucherEntryDO::getQuantity, FmsLedgerEntryVO::getQuantity)
                        .selectAs(FmsVoucherEntryDO::getUnitPrice, FmsLedgerEntryVO::getUnitPrice)
                        .selectAs(FmsVoucherEntryDO::getSort, FmsLedgerEntryVO::getSort)
                        .selectAs(FmsVoucherEntryDO::getAssistCombinationId,
                                FmsLedgerEntryVO::getAssistCombinationId)
                        .selectAs(FmsVoucherEntryDO::getAuxiliaries, FmsLedgerEntryVO::getAuxiliaries)
                        .eq(FmsVoucherEntryDO::getAccountSetId, accountSetId)
                        .lt(FmsVoucherDO::getVoucherTime, endTime)
                        .innerJoin(FmsVoucherDO.class, FmsVoucherDO::getId,
                                FmsVoucherEntryDO::getVoucherId)
                        .leftJoin(FmsVoucherWordDO.class, FmsVoucherWordDO::getId,
                                FmsVoucherDO::getVoucherWordId)
                        .orderByAsc(FmsVoucherDO::getVoucherTime)
                        .orderByAsc(FmsVoucherDO::getVoucherNumber)
                        .orderByAsc(FmsVoucherDO::getId)
                        .orderByAsc(FmsVoucherEntryDO::getSort)
                        .orderByAsc(FmsVoucherEntryDO::getId));
    }
}
