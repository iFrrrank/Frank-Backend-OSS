package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.vo.FmsIncomeStatementCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportFormulaUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportItemRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;

import java.util.List;

public interface FmsIncomeStatementService {

    /**
     * 获取利润表
     *
     * @param listReqVO 查询条件
     * @param userId    用户 Id
     * @return 利润表
     */
    List<FmsReportItemRespVO> getIncomeStatement(FmsReportListReqVO listReqVO, Long userId);

    /**
     * 检查利润表与资产负债表的勾稽关系和公式覆盖状态
     *
     * @param listReqVO 查询条件
     * @param userId    用户 Id
     * @return 检查结果
     */
    FmsIncomeStatementCheckRespVO checkIncomeStatement(FmsReportListReqVO listReqVO, Long userId);

    /**
     * 更新利润表公式
     *
     * @param updateReqVO 更新利润表公式请求
     * @param userId      用户 Id
     */
    void updateIncomeStatementFormula(FmsReportFormulaUpdateReqVO updateReqVO, Long userId);
}
