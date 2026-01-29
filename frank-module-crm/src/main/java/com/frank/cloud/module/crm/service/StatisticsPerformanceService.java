package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceRespVO;

import javax.validation.Valid;
import java.util.List;

public interface StatisticsPerformanceService {

    /**
     * 合同数量统计
     *
     * @param performanceReqVO 合同数量统计请求
     * @return 合同数量统计结果
     */
    List<StatisticsPerformanceRespVO> getContractCountPerformance(@Valid StatisticsPerformanceReqVO performanceReqVO);

    /**
     * 合同金额统计
     *
     * @param performanceReqVO 合同金额统计请求
     * @return 合同金额统计结果
     */
    List<StatisticsPerformanceRespVO> getContractPricePerformance(@Valid StatisticsPerformanceReqVO performanceReqVO);

    /**
     * 回款金额统计
     *
     * @param performanceReqVO 回款金额统计请求
     * @return 回款金额结果
     */
    List<StatisticsPerformanceRespVO> getReceivablePricePerformance(@Valid StatisticsPerformanceReqVO performanceReqVO);
}
