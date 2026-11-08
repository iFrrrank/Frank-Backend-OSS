package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.vo.FmsCashFlowAdjustmentRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowAdjustmentUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsCashFlowStatementUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportFormulaUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportItemRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;

import java.util.List;

public interface FmsCashFlowStatementService {

    /**
     * 获取现金流量表
     *
     * @param listReqVO 查询条件
     * @param userId    用户 Id
     * @return 现金流量表
     */
    List<FmsReportItemRespVO> getCashFlowStatement(FmsReportListReqVO listReqVO, Long userId);

    /**
     * 更新现金流量表
     *
     * @param updateReqVO 更新现金流量表请求
     * @param userId      用户 Id
     */
    void updateCashFlowStatement(FmsCashFlowStatementUpdateReqVO updateReqVO, Long userId);

    /**
     * 检查现金流量表取数依赖的资产负债表状态
     * 现金流量表本身无独立平衡关系，检查结果复用资产负债表检查，并汇总是否满足取数条件
     *
     * @param listReqVO 查询条件
     * @param userId    用户 Id
     * @return 检查结果
     */
    FmsCashFlowCheckRespVO checkCashFlowStatement(FmsReportListReqVO listReqVO, Long userId);

    /**
     * 获取现金流量辅助数据列表
     *
     * @param listReqVO 查询条件
     * @param userId    用户 Id
     * @return 现金流量辅助数据列表
     */
    List<FmsCashFlowAdjustmentRespVO> getCashFlowAdjustmentList(FmsReportListReqVO listReqVO, Long userId);

    /**
     * 更新现金流量辅助数据的人工调整金额
     *
     * @param updateReqVO 辅助数据请求
     * @param userId      用户 Id
     */
    void updateCashFlowAdjustment(FmsCashFlowAdjustmentUpdateReqVO updateReqVO, Long userId);

    /**
     * 更新现金流量辅助数据公式
     *
     * @param updateReqVO 更新现金流量辅助数据公式请求
     * @param userId      用户 Id
     */
    void updateCashFlowAdjustmentFormula(FmsReportFormulaUpdateReqVO updateReqVO, Long userId);
}
