package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.vo.StatisticFunnelSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessInversionRateSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByDateRespVO;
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

    /**
     * 获取新增商机分析（按日期）
     *
     * @param reqVO 新增商机分析请求
     * @return 新增商机分析结果
     */
    List<StatisticsBusinessSummaryByDateRespVO> getBusinessSummaryByDate(@Valid StatisticsFunnelReqVO reqVO);

    /**
     * 获取商机转化率分析（按日期）
     *
     * @param reqVO 商机转化率分析请求
     * @return 商机转化率分析结果
     */
    List<StatisticsBusinessInversionRateSummaryByDateRespVO> getBusinessInversionRateSummaryByDate(@Valid StatisticsFunnelReqVO reqVO);

    /**
     * 获取商机分页列表（按日期）
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<BusinessDO> getBusinessPageByDate(@Valid StatisticsFunnelReqVO pageVO);
}
