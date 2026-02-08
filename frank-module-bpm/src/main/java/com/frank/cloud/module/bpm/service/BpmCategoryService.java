package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmCategoryDO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategoryPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategorySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BpmCategoryService {

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    Long createCategory(@Valid BpmCategorySaveReqVO createReqVO);

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     */
    void updateCategory(@Valid BpmCategorySaveReqVO updateReqVO);

    /**
     * 批量更新流程分类排序
     *
     * @param ids 流程分类 Ids
     */
    void updateCategorySortBatch(List<Long> ids);

    /**
     * 删除流程分类
     *
     * @param id 流程分类 Id
     */
    void deleteCategory(Long id);

    /**
     * 获取流程分类
     *
     * @param id 流程分类 Id
     * @return 流程分类
     */
    BpmCategoryDO getCategory(Long id);

    /**
     * 获取流程分类分页列表
     *
     * @param pageReqVO 流程分类分页请求
     * @return 流程分类分页列表
     */
    PageResult<BpmCategoryDO> getCategoryPage(@Valid BpmCategoryPageReqVO pageReqVO);

    /**
     * 获取指定状态的流程分类列表
     *
     * @param status 流程分类状态
     * @return 流程分类列表
     */
    List<BpmCategoryDO> getCategoryListByStatus(Integer status);

    /**
     * 通过编码获取流程分类 Map
     *
     * @param codes 编号数组
     * @return 流程分类 Map
     */
    default Map<String, BpmCategoryDO> getCategoryMap(Collection<String> codes) {
        return convertMap(getCategoryListByCode(codes), BpmCategoryDO::getCode);
    }

    /**
     * 通过编码获取流程分类列表
     *
     * @param codes 编号数组
     * @return 流程分类列表
     */
    List<BpmCategoryDO> getCategoryListByCode(Collection<String> codes);
}
