package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByProductRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByUserRespVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmStatisticsCustomerService {

    /**
     * 获取客户总量分析（按日期）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    List<CrmStatisticsCustomerSummaryByDateRespVO> getCustomerSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户总量分析（按用户）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    List<CrmStatisticsCustomerSummaryByUserRespVO> getCustomerSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按日期）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<CrmStatisticsFollowUpSummaryByDateRespVO> getFollowUpSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按用户）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<CrmStatisticsFollowUpSummaryByUserRespVO> getFollowUpSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户跟进次数分析（按类型）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    List<CrmStatisticsFollowUpSummaryByTypeRespVO> getFollowUpSummaryByType(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户的首次合同、回款信息列表
     *
     * @param reqVO 客户请求
     * @return 客户的首次合同、回款信息列表
     */
    List<CrmStatisticsCustomerContractSummaryRespVO> getContractSummary(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取公海客户分析（按日期）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    List<CrmStatisticsPoolSummaryByDateRespVO> getPoolSummaryByDate(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取公海客户分析（按用户）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    List<CrmStatisticsPoolSummaryByUserRespVO> getPoolSummaryByUser(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期
     */
    List<CrmStatisticsCustomerDealCycleByDateRespVO> getCustomerDealCycleByDate(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<CrmStatisticsCustomerDealCycleByUserRespVO> getCustomerDealCycleByUser(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<CrmStatisticsCustomerDealCycleByAreaRespVO> getCustomerDealCycleByArea(@Valid CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    List<CrmStatisticsCustomerDealCycleByProductRespVO> getCustomerDealCycleByProduct(@Valid CrmStatisticsCustomerReqVO reqVO);
}
