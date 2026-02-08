package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPerformanceReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPerformanceRespVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmStatisticsPerformanceService {

    /**
     * 合同数量统计
     *
     * @param performanceReqVO 合同数量统计请求
     * @return 合同数量统计结果
     */
    List<CrmStatisticsPerformanceRespVO> getContractCountPerformance(@Valid CrmStatisticsPerformanceReqVO performanceReqVO);

    /**
     * 合同金额统计
     *
     * @param performanceReqVO 合同金额统计请求
     * @return 合同金额统计结果
     */
    List<CrmStatisticsPerformanceRespVO> getContractPricePerformance(@Valid CrmStatisticsPerformanceReqVO performanceReqVO);

    /**
     * 回款金额统计
     *
     * @param performanceReqVO 回款金额统计请求
     * @return 回款金额结果
     */
    List<CrmStatisticsPerformanceRespVO> getReceivablePricePerformance(@Valid CrmStatisticsPerformanceReqVO performanceReqVO);
}
