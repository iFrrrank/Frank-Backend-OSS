package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsFinanceIndicatorDO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceIndicatorSaveReqVO;

import java.util.List;

public interface FmsFinanceIndicatorService {

    /**
     * 创建首页财务指标
     *
     * @param reqVO  创建首页财务指标请求
     * @param userId 当前用户 Id
     * @return 指标 Id
     */
    Long createFinanceIndicator(FmsFinanceIndicatorSaveReqVO reqVO, Long userId);

    /**
     * 更新首页财务指标
     *
     * @param reqVO  更新首页财务指标请求
     * @param userId 当前用户 Id
     */
    void updateFinanceIndicator(FmsFinanceIndicatorSaveReqVO reqVO, Long userId);

    /**
     * 删除首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @param userId       当前用户 Id
     */
    void deleteFinanceIndicator(Long accountSetId, Long id, Long userId);

    /**
     * 获取首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @param userId       当前用户 Id
     * @return 财务指标
     */
    FmsFinanceIndicatorDO getFinanceIndicator(Long accountSetId, Long id, Long userId);

    /**
     * 获取首页财务指标列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 财务指标列表
     */
    List<FmsFinanceIndicatorDO> getFinanceIndicatorList(Long accountSetId, Long userId);

    /**
     * 获取已启用的首页财务指标列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 已启用的财务指标列表
     */
    List<FmsFinanceIndicatorDO> getEnabledFinanceIndicatorList(Long accountSetId, Long userId);

    /**
     * 初始化账套的默认首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     */
    void initializeDefaultFinanceIndicators(Long accountSetId, Long userId);
}
