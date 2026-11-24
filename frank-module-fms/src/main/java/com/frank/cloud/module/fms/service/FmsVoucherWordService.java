package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherWordSaveReqVO;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface FmsVoucherWordService {

    /**
     * 创建凭证字
     *
     * @param createReqVO 创建凭证字请求
     * @param userId      当前用户 Id
     * @return 凭证字 Id
     */
    Long createVoucherWord(FmsVoucherWordSaveReqVO createReqVO, Long userId);

    /**
     * 修改凭证字
     *
     * @param updateReqVO 修改凭证字请求
     * @param userId      当前用户 Id
     */
    void updateVoucherWord(FmsVoucherWordSaveReqVO updateReqVO, Long userId);

    /**
     * 删除凭证字
     *
     * @param accountSetId 账套 Id
     * @param id           凭证字 Id
     * @param userId       当前用户 Id
     */
    void deleteVoucherWord(Long accountSetId, Long id, Long userId);

    /**
     * 初始化账套默认凭证字
     *
     * @param accountSetId 账套 Id
     */
    void initializeDefaultVoucherWords(Long accountSetId);

    /**
     * 获取账套凭证字列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证字列表
     */
    List<FmsVoucherWordDO> getVoucherWordList(Long accountSetId);

    /**
     * 获取账套凭证字 Map
     *
     * @param accountSetId 账套 Id
     * @return 凭证字 Map
     */
    default Map<Long, FmsVoucherWordDO> getVoucherWordMap(Long accountSetId) {
        return convertMap(getVoucherWordList(accountSetId), FmsVoucherWordDO::getId);
    }

    /**
     * 获取账套凭证字 Map
     *
     * @param accountSetId 账套 Id
     * @return 凭证字 Map，key 为凭证字名称
     */
    default Map<String, FmsVoucherWordDO> getVoucherWordMapByName(Long accountSetId) {
        return convertMap(getVoucherWordList(accountSetId), FmsVoucherWordDO::getName);
    }

    /**
     * 获取账套凭证字列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 凭证字列表
     */
    List<FmsVoucherWordDO> getVoucherWordList(Long accountSetId, Long userId);

    /**
     * 校验并获取凭证字
     *
     * @param accountSetId 账套 Id
     * @param id           凭证字 Id
     * @return 凭证字
     */
    FmsVoucherWordDO validateVoucherWordExists(Long accountSetId, Long id);
}
