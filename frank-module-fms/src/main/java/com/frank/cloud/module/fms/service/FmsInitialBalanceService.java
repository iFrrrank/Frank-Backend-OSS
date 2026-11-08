package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsInitialBalanceSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsTrialBalanceRespVO;

import java.util.Collection;
import java.util.List;

public interface FmsInitialBalanceService {

    /**
     * 获取初始余额列表
     * 返回按科目层级展开的平铺列表，父级科目排在子级之前，父级余额由末级科目逐级汇总
     *
     * @param accountSetId 账套 Id
     * @param subjectType  科目类别
     * @param userId       用户 Id
     * @return 初始余额列表
     */
    List<FmsInitialBalanceRespVO> getInitialBalanceList(Long accountSetId, Integer subjectType, Long userId);

    /**
     * 保存初始余额
     *
     * @param saveReqVO 保存初始余额请求
     * @param userId    用户 Id
     */
    void saveInitialBalance(FmsInitialBalanceSaveReqVO saveReqVO, Long userId);

    /**
     * 获取试算平衡结果
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 试算平衡结果
     */
    FmsTrialBalanceRespVO getTrialBalance(Long accountSetId, Long userId);

    /**
     * 导入初始余额
     *
     * @param accountSetId 账套 Id
     * @param rows         Excel 数据
     * @param userId       用户 Id
     * @return 导入数量
     */
    int importInitialBalance(Long accountSetId, List<FmsInitialBalanceExcelVO> rows, Long userId);

    /**
     * 获取指定科目的初始余额数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 初始余额数量
     */
    Long getInitialBalanceCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 获取指定科目包含数量数据的初始余额数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 初始余额数量
     */
    Long getInitialBalanceQuantityCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 迁移科目的初始余额
     *
     * @param accountSetId    账套 Id
     * @param subjectId       科目 Id
     * @param targetSubjectId 目标科目 Id
     */
    void updateInitialBalanceSubject(Long accountSetId, Long subjectId, Long targetSubjectId);

    /**
     * 获取引用指定辅助核算项目的初始余额数量
     *
     * @param accountSetId     账套 Id
     * @param auxiliaryItemIds 辅助核算项目 Ids
     * @return 初始余额数量
     */
    Long getInitialBalanceCountByAuxiliaryItemIds(Long accountSetId, Collection<Long> auxiliaryItemIds);

    /**
     * 获取引用指定辅助核算类别的初始余额数量
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @return 初始余额数量
     */
    Long getInitialBalanceCountByAuxiliaryTypeId(Long accountSetId, Long auxiliaryTypeId);
}
