package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessInversionRateSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByEndStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StatisticsFunnelMapper {

    Long selectCustomerCountByDate(StatisticsFunnelReqVO reqVO);

    Long selectBusinessCountByDateAndEndStatus(@Param("reqVO") StatisticsFunnelReqVO reqVO, @Param("status") Integer status);

    List<StatisticsBusinessSummaryByEndStatusRespVO> selectBusinessSummaryListGroupByEndStatus(StatisticsFunnelReqVO reqVO);

    List<StatisticsBusinessSummaryByDateRespVO> selectBusinessSummaryGroupByDate(StatisticsFunnelReqVO reqVO);

    List<StatisticsBusinessInversionRateSummaryByDateRespVO> selectBusinessInversionRateSummaryByDate(StatisticsFunnelReqVO reqVO);
}
