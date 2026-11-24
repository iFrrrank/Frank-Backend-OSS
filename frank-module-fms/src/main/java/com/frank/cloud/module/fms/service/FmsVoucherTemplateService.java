package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsVoucherTemplateCategoryDO;
import com.frank.cloud.module.fms.entity.FmsVoucherTemplateDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateCategorySaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTemplateSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface FmsVoucherTemplateService {

    /**
     * 创建凭证模板分类
     *
     * @param createReqVO 创建凭证模板分类请求
     * @param userId      用户 Id
     * @return 分类 Id
     */
    Long createTemplateCategory(FmsVoucherTemplateCategorySaveReqVO createReqVO, Long userId);

    /**
     * 更新凭证模板分类
     *
     * @param updateReqVO 更新凭证模板分类请求
     * @param userId      用户 Id
     */
    void updateTemplateCategory(FmsVoucherTemplateCategorySaveReqVO updateReqVO, Long userId);

    /**
     * 删除凭证模板分类
     *
     * @param accountSetId 账套 Id
     * @param id           分类Id
     * @param userId       用户 Id
     */
    void deleteTemplateCategory(Long accountSetId, Long id, Long userId);

    /**
     * 获取凭证模板分类列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板分类列表
     */
    List<FmsVoucherTemplateCategoryDO> getTemplateCategoryList(Long accountSetId);

    /**
     * 获取凭证模板分类 Map
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板分类 Map
     */
    default Map<Long, FmsVoucherTemplateCategoryDO> getTemplateCategoryMap(Long accountSetId) {
        return convertMap(getTemplateCategoryList(accountSetId), FmsVoucherTemplateCategoryDO::getId);
    }

    /**
     * 创建凭证模板
     *
     * @param createReqVO 创建凭证模板请求
     * @param userId      用户 Id
     * @return 模板 Id
     */
    Long createVoucherTemplate(FmsVoucherTemplateSaveReqVO createReqVO, Long userId);

    /**
     * 更新凭证模板
     *
     * @param updateReqVO 更新凭证模板请求
     * @param userId      用户 Id
     */
    void updateVoucherTemplate(FmsVoucherTemplateSaveReqVO updateReqVO, Long userId);

    /**
     * 删除凭证模板
     *
     * @param accountSetId 账套 Id
     * @param id           模板Id
     * @param userId       用户 Id
     */
    void deleteVoucherTemplate(Long accountSetId, Long id, Long userId);

    /**
     * 获取凭证模板列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证模板列表
     */
    List<FmsVoucherTemplateDO> getVoucherTemplateList(Long accountSetId);

    /**
     * 获取使用指定科目的凭证模板数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 凭证模板数量
     */
    Long getVoucherTemplateCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 获取使用指定辅助核算项目的凭证模板数量
     *
     * @param accountSetId     账套 Id
     * @param auxiliaryItemIds 辅助核算项目 Ids
     * @return 凭证模板数量
     */
    Long getVoucherTemplateCountByAuxiliaryItemIds(Long accountSetId, Collection<Long> auxiliaryItemIds);

    /**
     * 获取使用指定辅助核算类别的凭证模板数量
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @return 凭证模板数量
     */
    Long getVoucherTemplateCountByAuxiliaryTypeId(Long accountSetId, Long auxiliaryTypeId);
}
