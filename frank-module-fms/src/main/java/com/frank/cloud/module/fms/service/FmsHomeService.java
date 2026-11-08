package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.vo.FmsHomeMetricDetailRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsHomeRespVO;

public interface FmsHomeService {

    /**
     * 获取首页
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 首页信息
     */
    FmsHomeRespVO getHome(Long accountSetId, Long userId);

    /**
     * 获取财务指标明细
     *
     * @param accountSetId 账套 Id
     * @param metricKey    指标标识
     * @param userId       当前用户 Id
     * @return 财务指标明细
     */
    FmsHomeMetricDetailRespVO getMetricDetail(Long accountSetId, String metricKey, Long userId);
}
