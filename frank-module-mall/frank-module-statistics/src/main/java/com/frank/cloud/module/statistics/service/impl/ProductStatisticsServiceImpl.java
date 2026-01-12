package com.frank.cloud.module.statistics.service.impl;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.pojo.SortablePageParam;
import com.frank.cloud.framework.common.util.object.PageUtils;
import com.frank.cloud.module.statistics.entity.ProductStatisticsDO;
import com.frank.cloud.module.statistics.entity.vo.DataComparisonRespVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsReqVO;
import com.frank.cloud.module.statistics.entity.vo.ProductStatisticsRespVO;
import com.frank.cloud.module.statistics.mapper.ProductStatisticsMapper;
import com.frank.cloud.module.statistics.service.ProductStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductStatisticsServiceImpl implements ProductStatisticsService {

    @Resource
    private ProductStatisticsMapper productStatisticsMapper;

    /**
     * 获取商品统计分析
     *
     * @param reqVO 商品统计分析请求
     * @return 商品统计分析
     */
    @Override
    public DataComparisonRespVO<ProductStatisticsRespVO> getProductStatisticsAnalyse(ProductStatisticsReqVO reqVO) {
        LocalDateTime beginTime = ArrayUtil.get(reqVO.getTimes(), 0);
        LocalDateTime endTime = ArrayUtil.get(reqVO.getTimes(), 1);

        // 统计数据
        ProductStatisticsRespVO value = productStatisticsMapper.selectVoByTimeBetween(reqVO);
        // 对照数据
        LocalDateTime referenceBeginTime = beginTime.minus(Duration.between(beginTime, endTime));
        ProductStatisticsReqVO referenceReqVO = new ProductStatisticsReqVO(new LocalDateTime[]{referenceBeginTime, beginTime});
        ProductStatisticsRespVO reference = productStatisticsMapper.selectVoByTimeBetween(referenceReqVO);
        return new DataComparisonRespVO<>(value, reference);
    }

    /**
     * 获取商品统计明细（日期维度）
     *
     * @param reqVO 商品统计明细请求（日期维度）
     * @return 商品统计明细（日期维度）
     */
    @Override
    public List<ProductStatisticsDO> getProductStatisticsList(ProductStatisticsReqVO reqVO) {
        return productStatisticsMapper.selectListByTimeBetween(reqVO);
    }

    /**
     * 获取商品统计排行榜分页列表（商品维度）
     *
     * @param reqVO     商品统计分析请求
     * @param pageParam 可排序的分页参数
     * @return 商品统计排行榜分页列表
     */
    @Override
    public PageResult<ProductStatisticsDO> getProductStatisticsRankPage(ProductStatisticsReqVO reqVO, SortablePageParam pageParam) {
        // 默认浏览量倒序
        PageUtils.buildDefaultSortingField(pageParam, ProductStatisticsDO::getBrowseCount);
        return productStatisticsMapper.selectPageGroupBySpuId(reqVO, pageParam);
    }
}
