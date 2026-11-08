package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsAuxiliaryCombinationDO;
import com.frank.cloud.module.fms.entity.FmsVoucherEntryDO;

import java.util.Collection;
import java.util.List;

public interface FmsAuxiliaryCombinationService {

    /**
     * 为凭证分录获取或创建辅助核算组合
     *
     * @param accountSetId 账套 Id
     * @param entries      凭证分录数组
     */
    void setAuxiliaryCombinationIds(Long accountSetId, List<FmsVoucherEntryDO> entries);

    /**
     * 保存辅助核算组合
     *
     * @param accountSetId 账套 Id
     * @param subjectId    科目 Id
     * @param items        辅助核算项目数组
     * @return 辅助核算组合
     */
    FmsAuxiliaryCombinationDO saveAuxiliaryCombination(Long accountSetId, Long subjectId,
                                                       List<FmsAuxiliaryCombinationDO.AuxiliaryItem> items);

    /**
     * 获取指定科目的辅助核算组合数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 辅助核算组合数量
     */
    Long getAuxiliaryCombinationCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 迁移科目的辅助核算组合
     *
     * @param accountSetId    账套 Id
     * @param subjectId       科目 Id
     * @param targetSubjectId 目标科目 Id
     */
    void updateAuxiliaryCombinationSubject(Long accountSetId, Long subjectId, Long targetSubjectId);

    /**
     * 删除包含指定辅助核算项目的组合
     *
     * @param accountSetId     账套 Id
     * @param auxiliaryItemIds 辅助核算项目 Ids
     */
    void deleteAuxiliaryCombinationByAuxiliaryItemIds(Long accountSetId, Collection<Long> auxiliaryItemIds);
}
