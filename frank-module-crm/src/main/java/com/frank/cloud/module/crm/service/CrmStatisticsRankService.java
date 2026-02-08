package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankRespVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmStatisticsRankService {

    /**
     * 获取合同金额排行榜
     *
     * @param rankingReqVO 合同金额排行请求
     * @return 合同金额排行榜
     */
    List<CrmStatisticsRankRespVO> getContractPriceRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取回款金额排行榜
     *
     * @param rankingReqVO 回款金额排行请求
     * @return 回款金额排行榜
     */
    List<CrmStatisticsRankRespVO> getReceivablePriceRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取签约合同数量排行榜
     *
     * @param rankingReqVO 签约合同数量排行请求
     * @return 签约合同数量排行榜
     */
    List<CrmStatisticsRankRespVO> getContractCountRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取产品销量排行榜
     *
     * @param rankingReqVO 产品销量排行请求
     * @return 产品销量排行榜
     */
    List<CrmStatisticsRankRespVO> getProductSalesRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取新增客户排行榜
     *
     * @param rankingReqVO 新增客户排行请求
     * @return 新增客户排行榜
     */
    List<CrmStatisticsRankRespVO> getCustomerCountRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取新增联系人数排行榜
     *
     * @param rankingReqVO 新增联系人数排行请求
     * @return 新增联系人数排行榜
     */
    List<CrmStatisticsRankRespVO> getContactsCountRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取跟进次数排行榜
     *
     * @param rankingReqVO 跟进次数排行请求
     * @return 跟进次数排行榜
     */
    List<CrmStatisticsRankRespVO> getFollowCountRank(@Valid CrmStatisticsRankReqVO rankingReqVO);

    /**
     * 获取跟进客户数排行榜
     *
     * @param rankingReqVO 跟进客户数排行请求
     * @return 跟进客户数排行榜
     */
    List<CrmStatisticsRankRespVO> getFollowCustomerCountRank(@Valid CrmStatisticsRankReqVO rankingReqVO);
}
