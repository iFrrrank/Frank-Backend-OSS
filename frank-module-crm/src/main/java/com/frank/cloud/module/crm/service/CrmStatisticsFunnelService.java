package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticFunnelSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsBusinessInversionRateSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsBusinessSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsBusinessSummaryByEndStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFunnelReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmStatisticsFunnelService {

    /**
     * 获取销售漏斗统计数据
     *
     * @param reqVO 销售漏斗统计分析请求
     * @return 销售漏斗统计分析请求结果
     */
    CrmStatisticFunnelSummaryRespVO getFunnelSummary(@Valid CrmStatisticsFunnelReqVO reqVO);

    /**
     * 获取商机结束状态统计
     *
     * @param reqVO 商机结束状态统计分析请求
     * @return 商机结束状态统计分析结果
     */
    List<CrmStatisticsBusinessSummaryByEndStatusRespVO> getBusinessSummaryByEndStatus(@Valid CrmStatisticsFunnelReqVO reqVO);

    /**
     * 获取新增商机分析（按日期）
     *
     * @param reqVO 新增商机分析请求
     * @return 新增商机分析结果
     */
    List<CrmStatisticsBusinessSummaryByDateRespVO> getBusinessSummaryByDate(@Valid CrmStatisticsFunnelReqVO reqVO);

    /**
     * 获取商机转化率分析（按日期）
     *
     * @param reqVO 商机转化率分析请求
     * @return 商机转化率分析结果
     */
    List<CrmStatisticsBusinessInversionRateSummaryByDateRespVO> getBusinessInversionRateSummaryByDate(@Valid CrmStatisticsFunnelReqVO reqVO);

    /**
     * 获取商机分页列表（按日期）
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<CrmBusinessDO> getBusinessPageByDate(@Valid CrmStatisticsFunnelReqVO pageVO);
}
