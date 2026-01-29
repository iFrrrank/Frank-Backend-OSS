package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByProductRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPoolSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPoolSummaryByUserRespVO;

import javax.validation.Valid;
import java.util.List;

public interface StatisticsCustomerService {

    /**
     * 获取客户总量分析（按日期）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    List<StatisticsCustomerSummaryByDateRespVO> getCustomerSummaryByDate(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户总量分析（按用户）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    List<StatisticsCustomerSummaryByUserRespVO> getCustomerSummaryByUser(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按日期）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<StatisticsFollowUpSummaryByDateRespVO> getFollowUpSummaryByDate(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按用户）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<StatisticsFollowUpSummaryByUserRespVO> getFollowUpSummaryByUser(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按类型）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<StatisticsFollowUpSummaryByTypeRespVO> getFollowUpSummaryByType(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户的首次合同、回款信息列表
     *
     * @param reqVO 客户请求
     * @return 客户的首次合同、回款信息列表
     */
    List<StatisticsCustomerContractSummaryRespVO> getContractSummary(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取公海客户分析（按日期）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    List<StatisticsPoolSummaryByDateRespVO> getPoolSummaryByDate(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取公海客户分析（按用户）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    List<StatisticsPoolSummaryByUserRespVO> getPoolSummaryByUser(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期
     */
    List<StatisticsCustomerDealCycleByDateRespVO> getCustomerDealCycleByDate(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<StatisticsCustomerDealCycleByUserRespVO> getCustomerDealCycleByUser(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<StatisticsCustomerDealCycleByAreaRespVO> getCustomerDealCycleByArea(@Valid StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<StatisticsCustomerDealCycleByProductRespVO> getCustomerDealCycleByProduct(@Valid StatisticsCustomerReqVO reqVO);
}
