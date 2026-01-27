package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.StatisticFunnelSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByEndStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;

import javax.validation.Valid;
import java.util.List;

public interface StatisticsFunnelService {

    /**
     * 获取销售漏斗统计数据
     *
     * @param reqVO 销售漏斗统计分析请求
     * @return 销售漏斗统计分析请求结果
     */
    StatisticFunnelSummaryRespVO getFunnelSummary(@Valid StatisticsFunnelReqVO reqVO);

    /**
     * 获取商机结束状态统计
     *
     * @param reqVO 商机结束状态统计分析请求
     * @return 商机结束状态统计分析结果
     */
    List<StatisticsBusinessSummaryByEndStatusRespVO> getBusinessSummaryByEndStatus(@Valid StatisticsFunnelReqVO reqVO);
}
