package com.frank.cloud.module.statistics.service;

import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsReqVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsRespVO;

public interface ProductStatisticsService {

    /**
     * 获取商品统计分析
     *
     * @param reqVO 获取商品统计分析请求
     * @return 商品统计分析
     */
    DataComparisonRespVO<ProductStatisticsRespVO> getProductStatisticsAnalyse(ProductStatisticsReqVO reqVO);
}
