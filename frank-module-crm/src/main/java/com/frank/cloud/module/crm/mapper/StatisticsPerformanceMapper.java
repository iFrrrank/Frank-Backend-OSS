package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPerformanceRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StatisticsPerformanceMapper {

    /**
     * 员工签约合同数量
     *
     * @param performanceReqVO 员工业绩统计请求
     * @return 员工签约合同数量
     */
    List<StatisticsPerformanceRespVO> selectContractCountPerformance(StatisticsPerformanceReqVO performanceReqVO);

    /**
     * 员工签约合同金额
     *
     * @param performanceReqVO 合同金额统计请求
     * @return 员工签约合同金额
     */
    List<StatisticsPerformanceRespVO> selectContractPricePerformance(StatisticsPerformanceReqVO performanceReqVO);

    /**
     * 员工回款金额
     *
     * @param performanceReqVO 回款金额统计请求
     * @return 员工回款金额
     */
    List<StatisticsPerformanceRespVO> selectReceivablePricePerformance(StatisticsPerformanceReqVO performanceReqVO);
}
