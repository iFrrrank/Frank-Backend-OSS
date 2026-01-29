package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.StatisticsRankReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsRankRespVO;

import javax.validation.Valid;
import java.util.List;

public interface StatisticsRankService {

    /**
     * 获取合同金额排行榜
     *
     * @param rankingReqVO 合同金额排行请求
     * @return 合同金额排行榜
     */
    List<StatisticsRankRespVO> getContractPriceRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取回款金额排行榜
     *
     * @param rankingReqVO 回款金额排行请求
     * @return 回款金额排行榜
     */
    List<StatisticsRankRespVO> getReceivablePriceRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取签约合同数量排行榜
     *
     * @param rankingReqVO 签约合同数量排行请求
     * @return 签约合同数量排行榜
     */
    List<StatisticsRankRespVO> getContractCountRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取产品销量排行榜
     *
     * @param rankingReqVO 产品销量排行请求
     * @return 产品销量排行榜
     */
    List<StatisticsRankRespVO> getProductSalesRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取新增客户排行榜
     *
     * @param rankingReqVO 新增客户排行请求
     * @return 新增客户排行榜
     */
    List<StatisticsRankRespVO> getCustomerCountRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取新增联系人数排行榜
     *
     * @param rankingReqVO 新增联系人数排行请求
     * @return 新增联系人数排行榜
     */
    List<StatisticsRankRespVO> getContactsCountRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取跟进次数排行榜
     *
     * @param rankingReqVO 跟进次数排行请求
     * @return 跟进次数排行榜
     */
    List<StatisticsRankRespVO> getFollowCountRank(@Valid StatisticsRankReqVO rankingReqVO);

    /**
     * 获取跟进客户数排行榜
     *
     * @param rankingReqVO 跟进客户数排行请求
     * @return 跟进客户数排行榜
     */
    List<StatisticsRankRespVO> getFollowCustomerCountRank(@Valid StatisticsRankReqVO rankingReqVO);
}
