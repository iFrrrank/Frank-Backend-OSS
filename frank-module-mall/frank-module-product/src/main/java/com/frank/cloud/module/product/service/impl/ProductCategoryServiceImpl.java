package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.ProductCategoryDO;
import com.frank.cloud.module.product.entity.vo.ProductCategoryListReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCategorySaveReqVO;
import com.frank.cloud.module.product.mapper.ProductCategoryMapper;
import com.frank.cloud.module.product.service.ProductCategoryService;
import com.frank.cloud.module.product.service.ProductSpuService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_DISABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_EXISTS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_HAVE_BIND_SPU;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_PARENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CATEGORY_PARENT_NOT_FIRST_LEVEL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_SAVE_FAIL_CATEGORY_LEVEL_ERROR;
import static com.frank.cloud.module.product.entity.ProductCategoryDO.CATEGORY_LEVEL;
import static com.frank.cloud.module.product.entity.ProductCategoryDO.PARENT_ID_NULL;

@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {

    @Resource
    private ProductCategoryMapper categoryMapper;

    @Resource
    @Lazy
    private ProductSpuService spuService;

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建商品分类请求
     * @return 商品分类 Id
     */
    @Override
    public Long createCategory(ProductCategorySaveReqVO createReqVO) {
        // 校验父分类存在
        validateParentProductCategory(createReqVO.getParentId());

        // 插入
        ProductCategoryDO category = BeanUtils.toBean(createReqVO, ProductCategoryDO.class);
        categoryMapper.insert(category);
        // 返回
        return category.getId();
    }

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新商品分类请求
     */
    @Override
    public void updateCategory(ProductCategorySaveReqVO updateReqVO) {
        // 校验分类是否存在
        validateProductCategoryExists(updateReqVO.getId());
        // 校验父分类存在
        validateParentProductCategory(updateReqVO.getParentId());

        // 更新
        ProductCategoryDO updateObj = BeanUtils.toBean(updateReqVO, ProductCategoryDO.class);
        categoryMapper.updateById(updateObj);
    }

    /**
     * 删除商品分类
     *
     * @param id 商品分类 Id
     */
    @Override
    public void deleteCategory(Long id) {
        // 校验分类是否存在
        validateProductCategoryExists(id);
        // 校验是否还有子分类
        if (categoryMapper.selectCountByParentId(id) > 0) {
            throw exception(CATEGORY_EXISTS_CHILDREN);
        }
        // 校验分类是否绑定了 SPU
        Long spuCount = spuService.getSpuCountByCategoryId(id);
        if (spuCount > 0) {
            throw exception(CATEGORY_HAVE_BIND_SPU);
        }
        // 删除
        categoryMapper.deleteById(id);
    }

    /**
     * 获取商品分类
     *
     * @param id 商品分类 Id
     * @return 商品分类
     */
    @Override
    public ProductCategoryDO getCategory(Long id) {
        return categoryMapper.selectById(id);
    }

    /**
     * 获取商品分类列表
     *
     * @param listReqVO 商品分类列表请求
     * @return 商品分类列表
     */
    @Override
    public List<ProductCategoryDO> getCategoryList(ProductCategoryListReqVO listReqVO) {
        return categoryMapper.selectList(listReqVO);
    }

    /**
     * 校验商品分类
     *
     * @param id 商品分类 Id
     */
    @Override
    public void validateCategory(Long id) {
        ProductCategoryDO category = categoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_NOT_EXISTS);
        }
        if (Objects.equals(category.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(CATEGORY_DISABLED, category.getName());
        }
    }

    /**
     * 获取商品分类层级
     *
     * @param id 商品分类 Id
     * @return 商品分类层级
     */
    @Override
    public Integer getCategoryLevel(Long id) {
        if (Objects.equals(id, PARENT_ID_NULL)) {
            return 0;
        }
        int level = 1;
        // for 的原因，是因为避免脏数据，导致可能的死循环。一般不会超过 100 层哈
        for (int i = 0; i < Byte.MAX_VALUE; i++) {
            // 如果没有父节点，break 结束
            ProductCategoryDO category = categoryMapper.selectById(id);
            if (category == null || Objects.equals(category.getParentId(), PARENT_ID_NULL)) {
                break;
            }
            // 继续递归父节点
            level++;
            id = category.getParentId();
        }
        return level;
    }

    /**
     * 校验商品分类是否有效。如下情况，视为无效：
     * 1. 商品分类 Id 不存在
     * 2. 商品分类被禁用
     * 3. 商品分类层级校验，必须使用第二级的商品分类及以下
     *
     * @param ids 商品分类 Ids
     */
    @Override
    public void validateCategoryList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 获取商品分类信息
        List<ProductCategoryDO> list = categoryMapper.selectByIds(ids);
        Map<Long, ProductCategoryDO> categoryMap = CollectionUtils.convertMap(list, ProductCategoryDO::getId);
        // 校验
        ids.forEach(id -> {
            // 校验分类是否存在
            ProductCategoryDO category = categoryMap.get(id);
            if (category == null) {
                throw exception(CATEGORY_NOT_EXISTS);
            }
            // 校验分类是否启用
            if (!CommonStatusEnum.ENABLE.getStatus().equals(category.getStatus())) {
                throw exception(CATEGORY_DISABLED, category.getName());
            }
            // 商品分类层级校验，必须使用第二级的商品分类
            if (getCategoryLevel(id) < CATEGORY_LEVEL) {
                throw exception(SPU_SAVE_FAIL_CATEGORY_LEVEL_ERROR);
            }
        });
    }

    /**
     * 校验父商品分类
     *
     * @param id 商品分类 Id
     */
    private void validateParentProductCategory(Long id) {
        // 如果是根分类，无需验证
        if (Objects.equals(id, PARENT_ID_NULL)) {
            return;
        }
        // 父分类不存在
        ProductCategoryDO category = categoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_PARENT_NOT_EXISTS);
        }
        // 父分类不能是二级分类
        if (!Objects.equals(category.getParentId(), PARENT_ID_NULL)) {
            throw exception(CATEGORY_PARENT_NOT_FIRST_LEVEL);
        }
    }

    /**
     * 校验商品分类是否存在
     *
     * @param id 商品分类 Id
     */
    private void validateProductCategoryExists(Long id) {
        ProductCategoryDO category = categoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_NOT_EXISTS);
        }
    }
}
