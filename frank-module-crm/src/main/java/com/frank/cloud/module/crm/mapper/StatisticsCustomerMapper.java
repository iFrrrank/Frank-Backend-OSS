package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByUserRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StatisticsCustomerMapper {

    /**
     * 获取新建客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByDateRespVO> selectCustomerCreateCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByDateRespVO> selectCustomerDealCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取新建客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectCustomerCreateCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectCustomerDealCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取合同总金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectContractPriceGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取合同回款金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectReceivablePriceGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByDateRespVO> selectFollowUpRecordCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByDateRespVO> selectFollowUpCustomerCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByUserRespVO> selectFollowUpRecordCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByUserRespVO> selectFollowUpCustomerCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按类型）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByTypeRespVO> selectFollowUpRecordCountGroupByType(StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户的首次合同、回款信息列表请求（用于【客户转化率】页面）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerContractSummaryRespVO> selectContractSummary(StatisticsCustomerReqVO reqVO);
}
