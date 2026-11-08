package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.enums.FmsCurrencyPresetEnum;
import com.frank.cloud.module.fms.entity.FmsCurrencyDO;
import com.frank.cloud.module.fms.entity.vo.FmsCurrencySaveReqVO;

import java.util.List;

public interface FmsCurrencyService {

    /**
     * 初始化本位币
     *
     * @param accountSetId   账套 Id
     * @param presetCurrency 预置币别
     * @return 本位币
     */
    FmsCurrencyDO initializeStandardCurrency(Long accountSetId, FmsCurrencyPresetEnum presetCurrency);

    /**
     * 创建币别
     *
     * @param createReqVO 创建币别请求
     * @param userId      用户 Id
     * @return 币别 Id
     */
    Long createCurrency(FmsCurrencySaveReqVO createReqVO, Long userId);

    /**
     * 更新币别
     *
     * @param updateReqVO 更新币别请求
     * @param userId      用户 Id
     */
    void updateCurrency(FmsCurrencySaveReqVO updateReqVO, Long userId);

    /**
     * 删除币别
     *
     * @param accountSetId 账套 Id
     * @param id           币别 Id
     * @param userId       用户 Id
     */
    void deleteCurrency(Long accountSetId, Long id, Long userId);

    /**
     * 获取币别列表
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 币别列表
     */
    List<FmsCurrencyDO> getCurrencyList(Long accountSetId, Long userId);

    /**
     * 获取币别
     *
     * @param accountSetId 账套 Id
     * @param id           币别 Id
     * @param userId       用户 Id
     * @return 币别
     */
    FmsCurrencyDO getCurrency(Long accountSetId, Long id, Long userId);

    /**
     * 校验并获取币别列表
     *
     * @param accountSetId 账套 Id
     * @param ids          币别 Ids
     * @return 币别列表
     */
    List<FmsCurrencyDO> validateCurrencyList(Long accountSetId, List<Long> ids);
}
