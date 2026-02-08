package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPortraitReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CrmStatisticsPortraitMapper {

    List<CrmStatisticCustomerAreaRespVO> selectSummaryListGroupByAreaId(CrmStatisticsPortraitReqVO reqVO);

    List<CrmStatisticCustomerIndustryRespVO> selectCustomerIndustryListGroupByIndustryId(CrmStatisticsPortraitReqVO reqVO);

    List<CrmStatisticCustomerSourceRespVO> selectCustomerSourceListGroupBySource(CrmStatisticsPortraitReqVO reqVO);

    List<CrmStatisticCustomerLevelRespVO> selectCustomerLevelListGroupByLevel(CrmStatisticsPortraitReqVO reqVO);
}
