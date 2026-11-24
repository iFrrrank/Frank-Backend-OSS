package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsAccountSetDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetInitializeReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface FmsAccountSetService {

    /**
     * 创建账套
     *
     * @param createReqVO 创建账套请求
     * @param userId      当前用户 Id
     * @return 账套 Id
     */
    Long createAccountSet(FmsAccountSetSaveReqVO createReqVO, Long userId);

    /**
     * 更新账套
     *
     * @param updateReqVO 更新账套请求
     * @param userId      当前用户 Id
     */
    void updateAccountSet(FmsAccountSetSaveReqVO updateReqVO, Long userId);

    /**
     * 更新账套会计制度
     *
     * @param accountSetId 账套 Id
     * @param standard     会计制度
     * @param userId       用户 Id
     */
    void updateAccountSetStandard(Long accountSetId, Integer standard, Long userId);

    /**
     * 初始化账套
     *
     * @param initializeReqVO 初始化信息
     * @param userId          当前用户 Id
     */
    void initializeAccountSet(FmsAccountSetInitializeReqVO initializeReqVO, Long userId);

    /**
     * 获取账套
     *
     * @param id 账套 Id
     * @return 账套
     */
    FmsAccountSetDO getAccountSet(Long id);

    /**
     * 校验账套存在并返回账套
     *
     * @param id 账套 Id
     * @return 账套
     */
    FmsAccountSetDO validateAccountSetExists(Long id);

    /**
     * 校验账套读取权限
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 账套
     */
    FmsAccountSetDO validateAccountSetReadPermission(Long accountSetId, Long userId);

    /**
     * 校验账套写入权限
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 账套
     */
    FmsAccountSetDO validateAccountSetWritePermission(Long accountSetId, Long userId);

    /**
     * 校验账套主管权限
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 账套
     */
    FmsAccountSetDO validateAccountSetOwnerPermission(Long accountSetId, Long userId);

    /**
     * 锁定账套，使同一账套的关键写操作串行执行
     *
     * @param accountSetId 账套 Id
     */
    void lockAccountSet(Long accountSetId);

    /**
     * 获取指定账套列表
     *
     * @param ids 账套 Ids
     * @return 账套列表
     */
    List<FmsAccountSetDO> getAccountSetList(Collection<Long> ids);

    /**
     * 获取指定账套 Map
     *
     * @param ids 账套 Ids
     * @return 账套 Map
     */
    default Map<Long, FmsAccountSetDO> getAccountSetMap(Collection<Long> ids) {
        return convertMap(getAccountSetList(ids), FmsAccountSetDO::getId);
    }
}
