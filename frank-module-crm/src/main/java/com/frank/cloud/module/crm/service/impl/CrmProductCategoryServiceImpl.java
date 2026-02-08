package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CrmProductCategoryDO;
import com.frank.cloud.module.crm.entity.vo.CrmProductCategoryCreateReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmProductCategoryListReqVO;
import com.frank.cloud.module.crm.mapper.CrmProductCategoryMapper;
import com.frank.cloud.module.crm.service.CrmProductCategoryService;
import com.frank.cloud.module.crm.service.CrmProductService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_EXISTS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_PARENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_PARENT_NOT_FIRST_LEVEL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_USED;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CATEGORY_UPDATE_SUCCESS;
import static com.frank.cloud.module.crm.entity.CrmProductCategoryDO.PARENT_ID_NULL;

@Service
public class CrmProductCategoryServiceImpl implements CrmProductCategoryService {

    @Resource
    private CrmProductCategoryMapper productCategoryMapper;

    @Resource
    @Lazy
    private CrmProductService productService;

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建产品分类请求
     * @return 产品分类 Id
     */
    @Override
    @LogRecord(type = CRM_PRODUCT_CATEGORY_TYPE, subType = CRM_PRODUCT_CATEGORY_CREATE_SUB_TYPE, bizNo = "{{#productCategoryId}}", success = CRM_PRODUCT_CATEGORY_CREATE_SUCCESS)
    public Long createProductCategory(CrmProductCategoryCreateReqVO createReqVO) {
        // 1.1 校验父分类存在
        validateParentProductCategory(createReqVO.getParentId());
        // 1.2 分类名称是否存在
        validateProductNameExists(null, createReqVO.getParentId(), createReqVO.getName());

        // 2. 插入分类
        CrmProductCategoryDO category = BeanUtils.toBean(createReqVO, CrmProductCategoryDO.class);
        productCategoryMapper.insert(category);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("productCategoryId", category.getId());
        return category.getId();
    }

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新产品分类请求
     */
    @Override
    @LogRecord(type = CRM_PRODUCT_CATEGORY_TYPE, subType = CRM_PRODUCT_CATEGORY_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_PRODUCT_CATEGORY_UPDATE_SUCCESS)
    public void updateProductCategory(CrmProductCategoryCreateReqVO updateReqVO) {
        // 1.1 校验存在
        validateProductCategoryExists(updateReqVO.getId());
        // 1.2 校验父分类存在
        validateParentProductCategory(updateReqVO.getParentId());
        // 1.3 分类名称是否存在
        validateProductNameExists(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());

        // 2. 更新分类
        CrmProductCategoryDO updateObj = BeanUtils.toBean(updateReqVO, CrmProductCategoryDO.class);
        productCategoryMapper.updateById(updateObj);
    }

    /**
     * 删除产品分类
     *
     * @param id 产品分类 Id
     */
    @Override
    @LogRecord(type = CRM_PRODUCT_CATEGORY_TYPE, subType = CRM_PRODUCT_CATEGORY_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_PRODUCT_CATEGORY_DELETE_SUCCESS)
    public void deleteProductCategory(Long id) {
        // 1.1 校验存在
        validateProductCategoryExists(id);
        // 1.2 校验是否还有子分类
        if (productCategoryMapper.selectCountByParentId(id) > 0) {
            throw exception(PRODUCT_CATEGORY_EXISTS_CHILDREN);
        }
        // 1.3 校验是否被产品使用
        if (productService.getProductByCategoryId(id) > 0) {
            throw exception(PRODUCT_CATEGORY_USED);
        }
        // 2. 删除
        productCategoryMapper.deleteById(id);
    }

    /**
     * 获取产品分类
     *
     * @param id 产品分类 Id
     * @return 产品分类
     */
    @Override
    public CrmProductCategoryDO getProductCategory(Long id) {
        return productCategoryMapper.selectById(id);
    }

    /**
     * 获取产品分类列表
     *
     * @param listReqVO 产品分类列表请求
     * @return 产品分类列表
     */
    @Override
    public List<CrmProductCategoryDO> getProductCategoryList(CrmProductCategoryListReqVO listReqVO) {
        return productCategoryMapper.selectList(listReqVO);
    }

    /**
     * 校验父分类是否有效
     *
     * @param id 父分类 Id
     */
    private void validateParentProductCategory(Long id) {
        // 如果是根分类，无需验证
        if (Objects.equals(id, PARENT_ID_NULL)) {
            return;
        }
        // 父分类不存在
        CrmProductCategoryDO category = productCategoryMapper.selectById(id);
        if (category == null) {
            throw exception(PRODUCT_CATEGORY_PARENT_NOT_EXISTS);
        }
        // 父分类不能是二级分类
        if (!Objects.equals(category.getParentId(), PARENT_ID_NULL)) {
            throw exception(PRODUCT_CATEGORY_PARENT_NOT_FIRST_LEVEL);
        }
    }

    /**
     * 校验产品名称是否存在
     *
     * @param id       产品分类 Id
     * @param parentId 产品父分类 Id
     * @param name     产品名称
     */
    private void validateProductNameExists(Long id, Long parentId, String name) {
        CrmProductCategoryDO category = productCategoryMapper.selectByParentIdAndName(parentId, name);
        if (category == null || category.getId().equals(id)) {
            return;
        }
        throw exception(PRODUCT_CATEGORY_EXISTS);
    }

    /**
     * 校验产品分类是否存在
     *
     * @param id 产品分类 Id
     */
    private void validateProductCategoryExists(Long id) {
        if (productCategoryMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_NOT_EXISTS);
        }
    }
}
