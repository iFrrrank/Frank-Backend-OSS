package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.statistics.entity.ProductStatisticsDO;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsReqVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsRespVO;

import java.util.List;

public interface ProductStatisticsService {

    /**
     * 获取商品统计分析
     *
     * @param reqVO 商品统计分析请求
     * @return 商品统计分析
     */
    DataComparisonRespVO<ProductStatisticsRespVO> getProductStatisticsAnalyse(ProductStatisticsReqVO reqVO);

    /**
     * 获取商品统计明细（日期维度）
     *
     * @param reqVO 商品统计明细请求（日期维度）
     * @return 商品统计明细（日期维度）
     */
    List<ProductStatisticsDO> getProductStatisticsList(ProductStatisticsReqVO reqVO);
}
