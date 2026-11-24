package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryTypeSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface FmsAuxiliaryTypeService {

    /**
     * 初始化系统预置辅助核算类别
     *
     * @param accountSetId 账套 Id
     */
    void initializeDefaultTypes(Long accountSetId);

    /**
     * 创建辅助核算类别
     *
     * @param createReqVO 创建辅助核算类别请求
     * @param userId      当前用户 Id
     * @return Id
     */
    Long createAuxiliaryType(FmsAuxiliaryTypeSaveReqVO createReqVO, Long userId);

    /**
     * 更新辅助核算类别
     *
     * @param updateReqVO 更新辅助核算类别请求
     * @param userId      当前用户 Id
     */
    void updateAuxiliaryType(FmsAuxiliaryTypeSaveReqVO updateReqVO, Long userId);

    /**
     * 删除辅助核算类别
     *
     * @param accountSetId 账套 Id
     * @param id           Id
     * @param userId       当前用户 Id
     */
    void deleteAuxiliaryType(Long accountSetId, Long id, Long userId);

    /**
     * 获取辅助核算类别
     *
     * @param accountSetId 账套 Id
     * @param id           辅助核算类别 Id
     * @param userId       当前用户 Id
     * @return 辅助核算类别
     */
    FmsAuxiliaryTypeDO getAuxiliaryType(Long accountSetId, Long id, Long userId);

    /**
     * 获取辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 辅助核算类别列表
     */
    List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Long accountSetId, Long userId);

    /**
     * 获取账套的辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @return 辅助核算类别列表
     */
    List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Long accountSetId);

    /**
     * 获取辅助核算类别列表
     *
     * @param ids 辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Collection<Long> ids);

    /**
     * 获取辅助核算类别 Map
     *
     * @param ids 辅助核算类别 Ids
     * @return 辅助核算类别 Map
     */
    default Map<Long, FmsAuxiliaryTypeDO> getAuxiliaryTypeMap(Collection<Long> ids) {
        return convertMap(getAuxiliaryTypeList(ids), FmsAuxiliaryTypeDO::getId);
    }

    /**
     * 获取账套的辅助核算类别 Map
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 辅助核算类别 Map
     */
    default Map<Long, FmsAuxiliaryTypeDO> getAuxiliaryTypeMap(Long accountSetId, Long userId) {
        return convertMap(getAuxiliaryTypeList(accountSetId, userId), FmsAuxiliaryTypeDO::getId);
    }

    /**
     * 获取辅助核算类别名称与 Id Map
     *
     * @param accountSetId 账套 Id
     * @return 辅助核算类别名称与 Id Map
     */
    default Map<String, Long> getAuxiliaryTypeIdMap(Long accountSetId) {
        return convertMap(getAuxiliaryTypeList(accountSetId), FmsAuxiliaryTypeDO::getName, FmsAuxiliaryTypeDO::getId);
    }

    /**
     * 校验并获取辅助核算类别列表
     *
     * @param ids 辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    List<FmsAuxiliaryTypeDO> validateAuxiliaryTypeList(Collection<Long> ids);

    /**
     * 校验并获取辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @param ids          辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    List<FmsAuxiliaryTypeDO> validateAuxiliaryTypeList(Long accountSetId, Collection<Long> ids);
}
