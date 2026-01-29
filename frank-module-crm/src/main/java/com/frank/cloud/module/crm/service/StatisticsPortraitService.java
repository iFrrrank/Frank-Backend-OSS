package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.StatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPortraitReqVO;

import javax.validation.Valid;
import java.util.List;

public interface StatisticsPortraitService {

    /**
     * 获取客户地区统计数据
     *
     * @param reqVO 客户地区统计请求
     * @return 客户地区统计数据
     */
    List<StatisticCustomerAreaRespVO> getCustomerSummaryByArea(@Valid StatisticsPortraitReqVO reqVO);

    /**
     * 获取客户行业统计数据
     *
     * @param reqVO 客户行业统计请求
     * @return 客户行业统计数据
     */
    List<StatisticCustomerIndustryRespVO> getCustomerSummaryByIndustry(@Valid StatisticsPortraitReqVO reqVO);

    /**
     * 获取客户级别统计数据
     *
     * @param reqVO 客户级别统计请求
     * @return 客户级别统计数据
     */
    List<StatisticCustomerLevelRespVO> getCustomerSummaryByLevel(@Valid StatisticsPortraitReqVO reqVO);

    /**
     * 获取客户来源统计数据
     *
     * @param reqVO 客户来源统计请求
     * @return 客户来源统计数据
     */
    List<StatisticCustomerSourceRespVO> getCustomerSummaryBySource(@Valid StatisticsPortraitReqVO reqVO);
}
