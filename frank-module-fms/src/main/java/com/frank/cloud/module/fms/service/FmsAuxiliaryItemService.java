package com.frank.cloud.module.fms.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryItemDO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryItemImportExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryItemImportRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryItemPageReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryItemSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface FmsAuxiliaryItemService {

    /**
     * 创建辅助核算项目
     *
     * @param createReqVO 创建辅助核算项目请求
     * @param userId      当前用户 Id
     * @return 辅助核算项目 Id
     */
    Long createAuxiliaryItem(FmsAuxiliaryItemSaveReqVO createReqVO, Long userId);

    /**
     * 更新辅助核算项目
     *
     * @param updateReqVO 更新辅助核算项目请求
     * @param userId      当前用户 Id
     */
    void updateAuxiliaryItem(FmsAuxiliaryItemSaveReqVO updateReqVO, Long userId);

    /**
     * 删除辅助核算项目
     *
     * @param accountSetId 账套 Id
     * @param ids          Ids
     * @param userId       当前用户 Id
     */
    void deleteAuxiliaryItemList(Long accountSetId, List<Long> ids, Long userId);

    /**
     * 更新辅助核算项目状态
     *
     * @param accountSetId 账套 Id
     * @param id           Id
     * @param status       状态
     * @param userId       当前用户 Id
     */
    void updateAuxiliaryItemStatus(Long accountSetId, Long id, Integer status, Long userId);

    /**
     * 导入辅助核算项目
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @param importItems     导入项目数组
     * @param userId          当前用户 Id
     * @return 导入结果
     */
    FmsAuxiliaryItemImportRespVO importAuxiliaryItemList(Long accountSetId, Long auxiliaryTypeId,
                                                         List<FmsAuxiliaryItemImportExcelVO> importItems, Long userId);

    /**
     * 获取辅助核算项目分页列表
     *
     * @param pageReqVO 辅助核算项目分页请求
     * @param userId    当前用户 Id
     * @return 辅助核算项目分页列表
     */
    PageResult<FmsAuxiliaryItemDO> getAuxiliaryItemPage(FmsAuxiliaryItemPageReqVO pageReqVO, Long userId);

    /**
     * 获取辅助核算项目
     *
     * @param accountSetId 账套 Id
     * @param id           辅助核算项目 Id
     * @param userId       当前用户 Id
     * @return 辅助核算项目
     */
    FmsAuxiliaryItemDO getAuxiliaryItem(Long accountSetId, Long id, Long userId);

    /**
     * 获取辅助核算项目列表
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @param userId          当前用户 Id
     * @return 辅助核算项目列表
     */
    List<FmsAuxiliaryItemDO> getAuxiliaryItemList(Long accountSetId, Long auxiliaryTypeId, Long userId);

    /**
     * 获取指定状态的辅助核算项目列表
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @param status          状态
     * @param userId          当前用户 Id
     * @return 辅助核算项目列表
     */
    List<FmsAuxiliaryItemDO> getAuxiliaryItemListByAccountSetIdAndAuxiliaryTypeIdAndStatus(Long accountSetId, Long auxiliaryTypeId,
                                                                                           Integer status,
                                                                                           Long userId);

    /**
     * 获取账套的全部辅助核算项目
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 辅助核算项目列表
     */
    List<FmsAuxiliaryItemDO> getAuxiliaryItemListByAccountSetId(Long accountSetId, Long userId);

    /**
     * 获取账套的辅助核算项目 Map
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 辅助核算项目 Map，键为“类别 Id | 项目编码”
     */
    default Map<String, FmsAuxiliaryItemDO> getAuxiliaryItemMapByTypeIdAndCode(Long accountSetId, Long userId) {
        return convertMap(getAuxiliaryItemListByAccountSetId(accountSetId, userId), item -> item.getAuxiliaryTypeId() + "|" + item.getCode());
    }

    /**
     * 获取指定辅助核算类别的项目数量
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @return 辅助核算项目数量
     */
    Long getAuxiliaryItemCountByAuxiliaryTypeId(Long accountSetId, Long auxiliaryTypeId);

    /**
     * 校验并获取辅助核算项目列表
     *
     * @param accountSetId 账套 Id
     * @param ids          辅助核算项目 Ids
     * @return 辅助核算项目列表
     */
    List<FmsAuxiliaryItemDO> validateAuxiliaryItemList(Long accountSetId, Collection<Long> ids);
}
