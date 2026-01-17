package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.vo.CategoryPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.CategorySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CategoryService {

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    Long createCategory(@Valid CategorySaveReqVO createReqVO);

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     */
    void updateCategory(@Valid CategorySaveReqVO updateReqVO);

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
    CategoryDO getCategory(Long id);

    /**
     * 获取流程分类分页列表
     *
     * @param pageReqVO 流程分类分页请求
     * @return 流程分类分页列表
     */
    PageResult<CategoryDO> getCategoryPage(@Valid CategoryPageReqVO pageReqVO);

    /**
     * 获取指定状态的流程分类列表
     *
     * @param status 流程分类状态
     * @return 流程分类列表
     */
    List<CategoryDO> getCategoryListByStatus(Integer status);

    /**
     * 通过编码获取流程分类 Map
     *
     * @param codes 编号数组
     * @return 流程分类 Map
     */
    default Map<String, CategoryDO> getCategoryMap(Collection<String> codes) {
        return convertMap(getCategoryListByCode(codes), CategoryDO::getCode);
    }

    /**
     * 通过编码获取流程分类列表
     *
     * @param codes 编号数组
     * @return 流程分类列表
     */
    List<CategoryDO> getCategoryListByCode(Collection<String> codes);
}
