package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.module.crm.entity.vo.StatisticsRankReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsRankRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StatisticsRankMapper {

    /**
     * 查询合同金额排行榜
     *
     * @param rankReqVO 合同金额排行请求
     * @return 合同金额排行榜
     */
    List<StatisticsRankRespVO> selectContractPriceRank(StatisticsRankReqVO rankReqVO);

    /**
     * 查询回款金额排行榜
     *
     * @param rankReqVO 回款金额排行请求
     * @return 回款金额排行榜
     */
    List<StatisticsRankRespVO> selectReceivablePriceRank(StatisticsRankReqVO rankReqVO);
}
