package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPortraitReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmStatisticsPortraitService {

    /**
     * 获取客户地区统计数据
     *
     * @param reqVO 客户地区统计请求
     * @return 客户地区统计数据
     */
    List<CrmStatisticCustomerAreaRespVO> getCustomerSummaryByArea(@Valid CrmStatisticsPortraitReqVO reqVO);

    /**
     * 获取客户行业统计数据
     *
     * @param reqVO 客户行业统计请求
     * @return 客户行业统计数据
     */
    List<CrmStatisticCustomerIndustryRespVO> getCustomerSummaryByIndustry(@Valid CrmStatisticsPortraitReqVO reqVO);

    /**
     * 获取客户级别统计数据
     *
     * @param reqVO 客户级别统计请求
     * @return 客户级别统计数据
     */
    List<CrmStatisticCustomerLevelRespVO> getCustomerSummaryByLevel(@Valid CrmStatisticsPortraitReqVO reqVO);

    /**
     * 获取客户来源统计数据
     *
     * @param reqVO 客户来源统计请求
     * @return 客户来源统计数据
     */
    List<CrmStatisticCustomerSourceRespVO> getCustomerSummaryBySource(@Valid CrmStatisticsPortraitReqVO reqVO);
}
