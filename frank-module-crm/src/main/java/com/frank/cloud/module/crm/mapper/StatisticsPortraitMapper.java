package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.StatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPortraitReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StatisticsPortraitMapper {

    List<StatisticCustomerAreaRespVO> selectSummaryListGroupByAreaId(StatisticsPortraitReqVO reqVO);

    List<StatisticCustomerIndustryRespVO> selectCustomerIndustryListGroupByIndustryId(StatisticsPortraitReqVO reqVO);

    List<StatisticCustomerSourceRespVO> selectCustomerSourceListGroupBySource(StatisticsPortraitReqVO reqVO);

    List<StatisticCustomerLevelRespVO> selectCustomerLevelListGroupByLevel(StatisticsPortraitReqVO reqVO);
}
