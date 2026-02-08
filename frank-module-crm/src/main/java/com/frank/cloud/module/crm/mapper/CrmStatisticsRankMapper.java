package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CrmStatisticsRankMapper {

    /**
     * 查询合同金额排行榜
     *
     * @param rankReqVO 合同金额排行请求
     * @return 合同金额排行榜
     */
    List<CrmStatisticsRankRespVO> selectContractPriceRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询回款金额排行榜
     *
     * @param rankReqVO 回款金额排行请求
     * @return 回款金额排行榜
     */
    List<CrmStatisticsRankRespVO> selectReceivablePriceRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询签约合同数量排行榜
     *
     * @param rankReqVO 签约合同数量排行请求
     * @return 签约合同数量排行榜
     */
    List<CrmStatisticsRankRespVO> selectContractCountRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询产品销量排行榜
     *
     * @param rankReqVO 产品销量排行请求
     * @return 产品销量排行榜
     */
    List<CrmStatisticsRankRespVO> selectProductSalesRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询新增客户排行榜
     *
     * @param rankReqVO 新增客户排行请求
     * @return 新增客户排行榜
     */
    List<CrmStatisticsRankRespVO> selectCustomerCountRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询联系人数量排行榜
     *
     * @param rankReqVO 新增联系人数排行请求
     * @return 新增联系人数排行榜
     */
    List<CrmStatisticsRankRespVO> selectContactsCountRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询跟进次数排行榜
     *
     * @param rankReqVO 跟进次数排行请求
     * @return 跟进次数排行榜
     */
    List<CrmStatisticsRankRespVO> selectFollowCountRank(CrmStatisticsRankReqVO rankReqVO);

    /**
     * 查询跟进客户数排行榜
     *
     * @param rankReqVO 跟进客户数排行请求
     * @return 跟进客户数排行榜
     */
    List<CrmStatisticsRankRespVO> selectFollowCustomerCountRank(CrmStatisticsRankReqVO rankReqVO);
}
