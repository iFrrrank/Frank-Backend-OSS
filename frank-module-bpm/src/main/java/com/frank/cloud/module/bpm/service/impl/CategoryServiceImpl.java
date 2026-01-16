package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.CategoryDO;
import com.frank.cloud.module.bpm.entity.vo.CategorySaveReqVO;
import com.frank.cloud.module.bpm.mapper.CategoryMapper;
import com.frank.cloud.module.bpm.service.CategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_NOT_EXISTS;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Resource
    private CategoryMapper categoryMapper;

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    @Override
    public Long createCategory(CategorySaveReqVO createReqVO) {
        // 校验唯一
        validateCategoryNameUnique(createReqVO);
        validateCategoryCodeUnique(createReqVO);
        // 插入
        CategoryDO category = BeanUtils.toBean(createReqVO, CategoryDO.class);
        categoryMapper.insert(category);
        return category.getId();
    }

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     */
    @Override
    public void updateCategory(CategorySaveReqVO updateReqVO) {
        // 校验存在
        validateCategoryExists(updateReqVO.getId());
        validateCategoryNameUnique(updateReqVO);
        validateCategoryCodeUnique(updateReqVO);
        // 更新
        CategoryDO updateObj = BeanUtils.toBean(updateReqVO, CategoryDO.class);
        categoryMapper.updateById(updateObj);
    }

    /**
     * 校验流程分类名称是否唯一
     *
     * @param updateReqVO 更新流程分类名称请求
     */
    private void validateCategoryNameUnique(CategorySaveReqVO updateReqVO) {
        CategoryDO category = categoryMapper.selectByName(updateReqVO.getName());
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
    private void validateCategoryCodeUnique(CategorySaveReqVO updateReqVO) {
        CategoryDO category = categoryMapper.selectByCode(updateReqVO.getCode());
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
    private CategoryDO validateCategoryExists(Long id) {
        CategoryDO category = categoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_NOT_EXISTS);
        }
        return category;
    }
}
