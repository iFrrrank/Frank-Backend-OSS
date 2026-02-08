package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmCategoryDO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategoryPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategorySaveReqVO;
import com.frank.cloud.module.bpm.mapper.BpmCategoryMapper;
import com.frank.cloud.module.bpm.service.BpmCategoryService;
import com.frank.cloud.module.bpm.service.BpmModelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_DELETE_FAIL_MODEL_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_NOT_EXISTS;

@Service
public class BpmCategoryServiceImpl implements BpmCategoryService {

    @Resource
    private BpmCategoryMapper categoryMapper;

    @Resource
    private BpmModelService modelService;

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    @Override
    public Long createCategory(BpmCategorySaveReqVO createReqVO) {
        // 校验流程分类名称是否唯一
        validateCategoryNameUnique(createReqVO);
        validateCategoryCodeUnique(createReqVO);
        // 插入
        BpmCategoryDO category = BeanUtils.toBean(createReqVO, BpmCategoryDO.class);
        categoryMapper.insert(category);
        return category.getId();
    }

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     */
    @Override
    public void updateCategory(BpmCategorySaveReqVO updateReqVO) {
        // 校验流程分类是否存在
        validateCategoryExists(updateReqVO.getId());
        validateCategoryNameUnique(updateReqVO);
        validateCategoryCodeUnique(updateReqVO);
        // 更新
        BpmCategoryDO updateObj = BeanUtils.toBean(updateReqVO, BpmCategoryDO.class);
        categoryMapper.updateById(updateObj);
    }

    /**
     * 批量更新流程分类排序
     *
     * @param ids 流程分类 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCategorySortBatch(List<Long> ids) {
        // 校验分类都存在
        List<BpmCategoryDO> categories = categoryMapper.selectByIds(ids);
        if (categories.size() != ids.size()) {
            throw exception(CATEGORY_NOT_EXISTS);
        }

        // 批量更新排序
        List<BpmCategoryDO> updateList = IntStream.range(0, ids.size())
                .mapToObj(index -> new BpmCategoryDO().setId(ids.get(index)).setSort(index))
                .collect(Collectors.toList());
        categoryMapper.updateBatch(updateList);
    }

    /**
     * 删除流程分类
     *
     * @param id 流程分类 Id
     */
    @Override
    public void deleteCategory(Long id) {
        // 校验流程分类是否存在
        BpmCategoryDO category = validateCategoryExists(id);
        // 校验是否被流程模型使用
        Long count = modelService.getModelCountByCategory(category.getCode());
        if (count > 0) {
            throw exception(CATEGORY_DELETE_FAIL_MODEL_USED, category.getName());
        }
        // 删除
        categoryMapper.deleteById(id);
    }

    /**
     * 获取流程分类
     *
     * @param id 流程分类 Id
     * @return 流程分类
     */
    @Override
    public BpmCategoryDO getCategory(Long id) {
        return categoryMapper.selectById(id);
    }

    /**
     * 获取流程分类分页列表
     *
     * @param pageReqVO 流程分类分页请求
     * @return 流程分类分页列表
     */
    @Override
    public PageResult<BpmCategoryDO> getCategoryPage(BpmCategoryPageReqVO pageReqVO) {
        return categoryMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的流程分类列表
     *
     * @param status 流程分类状态
     * @return 流程分类列表
     */
    @Override
    public List<BpmCategoryDO> getCategoryListByStatus(Integer status) {
        return categoryMapper.selectListByStatus(status);
    }

    /**
     * 通过编码获取流程分类列表
     *
     * @param codes 编号数组
     * @return 流程分类列表
     */
    @Override
    public List<BpmCategoryDO> getCategoryListByCode(Collection<String> codes) {
        if (CollUtil.isEmpty(codes)) {
            return Collections.emptyList();
        }
        return categoryMapper.selectListByCode(codes);
    }

    /**
     * 校验流程分类名称是否唯一
     *
     * @param updateReqVO 更新流程分类名称请求
     */
    private void validateCategoryNameUnique(BpmCategorySaveReqVO updateReqVO) {
        BpmCategoryDO category = categoryMapper.selectByName(updateReqVO.getName());
        if (category == null || ObjUtil.equal(category.getId(), updateReqVO.getId())) {
            return;
        }
        throw exception(CATEGORY_NAME_DUPLICATE, updateReqVO.getName());
    }

    /**
     * 校验流程分类标志是否唯一
     *
     * @param updateReqVO 更新流程分类标志请求
     */
    private void validateCategoryCodeUnique(BpmCategorySaveReqVO updateReqVO) {
        BpmCategoryDO category = categoryMapper.selectByCode(updateReqVO.getCode());
        if (category == null || ObjUtil.equal(category.getId(), updateReqVO.getId())) {
            return;
        }
        throw exception(CATEGORY_CODE_DUPLICATE, updateReqVO.getCode());
    }

    /**
     * 校验流程分类是否存在
     *
     * @param id 流程分类 Id
     * @return 流程分类
     */
    private BpmCategoryDO validateCategoryExists(Long id) {
        BpmCategoryDO category = categoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_NOT_EXISTS);
        }
        return category;
    }
}
