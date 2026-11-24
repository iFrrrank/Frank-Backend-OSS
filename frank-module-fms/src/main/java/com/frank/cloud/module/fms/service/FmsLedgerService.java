package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerAuxiliaryListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerEntryVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerGeneralRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerMultiColumnRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerQuantityDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerQuantityGeneralRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerSubjectBalanceRespVO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface FmsLedgerService {

    /**
     * 获取指定期间的账簿凭证分录列表
     *
     * @param accountSetId 账套 Id
     * @param beginTime    开始时间
     * @param endTime      结束时间
     * @param userId       用户 Id
     * @return 凭证分录列表
     */
    List<FmsLedgerEntryVO> getEntryList(Long accountSetId, LocalDateTime beginTime, LocalDateTime endTime, Long userId);

    /**
     * 获取指定辅助核算组合的余额
     *
     * @param accountSetId     账套 Id
     * @param month            会计期间
     * @param subjectId        科目 Id
     * @param auxiliaryItemIds 辅助核算项目 Ids
     * @param userId           用户 Id
     * @return 借方为正、贷方为负的余额
     */
    BigDecimal getAuxiliaryCombinationBalance(Long accountSetId, String month, Long subjectId, Collection<Long> auxiliaryItemIds, Long userId);

    /**
     * 获取明细账列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 明细账列表
     */
    List<FmsLedgerDetailRespVO> getDetailList(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取指定期间有发生额的明细账科目树
     *
     * @param listReqVO 查询参数
     * @param userId    用户 Id
     * @return 科目列表
     */
    List<FmsSubjectDO> getDetailSubjectList(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取总账列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 总账列表
     */
    List<FmsLedgerGeneralRespVO> getGeneralList(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取科目余额表列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 科目余额表列表
     */
    List<FmsLedgerSubjectBalanceRespVO> getSubjectBalanceList(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取多栏账
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 多栏账
     */
    FmsLedgerMultiColumnRespVO getMultiColumn(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取核算项目明细账列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 核算项目明细账列表
     */
    List<FmsLedgerAuxiliaryDetailRespVO> getAuxiliaryDetailList(FmsLedgerAuxiliaryListReqVO listReqVO, Long userId);

    /**
     * 获取核算项目余额表列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 核算项目余额表列表
     */
    List<FmsLedgerAuxiliaryBalanceRespVO> getAuxiliaryBalanceList(FmsLedgerAuxiliaryListReqVO listReqVO, Long userId);

    /**
     * 获取数量金额明细账列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 数量金额明细账列表
     */
    List<FmsLedgerQuantityDetailRespVO> getQuantityDetailList(FmsLedgerListReqVO listReqVO, Long userId);

    /**
     * 获取数量金额总账列表
     *
     * @param listReqVO 列表查询参数
     * @param userId    用户 Id
     * @return 数量金额总账列表
     */
    List<FmsLedgerQuantityGeneralRespVO> getQuantityGeneralList(FmsLedgerListReqVO listReqVO, Long userId);
}
